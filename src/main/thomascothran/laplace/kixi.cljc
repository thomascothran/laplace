(ns thomascothran.laplace.kixi
  "Extend protocols to Kixi. CLJ/CLJS compatible"
  (:require [thomascothran.laplace.distribution :as d]
            [thomascothran.laplace.distribution.kixi]
            [hyperfiddle.rcf :refer [tests]]
            [kixi.stats.distribution :as dist]))

;; TODO Remove this
(defn quantiles
  [histogram & [{quantile-step :histogram/quantile-step
                 :or           {quantile-step 1}
                 :as           _opts}]]
  (->> (range 0 100 quantile-step)
       (mapv #(d/quantile histogram (/ % 100)))))

(tests
 "Quantiles function should work"
 (count (quantiles (dist/uniform {:a 0 :b 10})))
 := 100)

(defn occurrences->categorical-dist
  "Turn a sequence of occurrences into a
  categorical distribution.

  For example, suppose that the stories completed
  in the last 4 sprints are `[20, 30, 35]`. We want
  to turn this sequence into a categorical distribution."
  [xs]
  (let [occurrence-count (count xs)]
    (->> (frequencies xs)
         (reduce-kv (fn [m k v]
                      (assoc m k (/ v occurrence-count)))
                    {})
         (dist/categorical))))

(tests
 "occurrences->categorical-dist"
 (->> [20 30 40]
      occurrences->categorical-dist
      (dist/sample-summary 20)))
  ;;:= {20 11, 30 4, 40 5}




