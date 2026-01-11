(ns thomascothran.laplace.distributions.uniform
  (:require [thomascothran.laplace.distribution.proto :as proto]))
 

(defn sampler
  [^Number a ^Number b]
  (fn []
    (+ a
       (rand-int (- (inc b) a)))))

(defn- ->quantile
  [^Number a ^Number b ^Number q]
  (+ a (* q (- b a))))

(comment 
  (= 4.0
     (->quantile 2 10 0.25)))

(defrecord UniformDistribution
           [^Number a ^Number b]

  proto/Distribution
  (cdf [_ x]
    (cond (< x a) 0
          (< x b) 0
          :else (/ (- x a)
                   (- b a))))

  proto/Sampleable
  (sample [_] (repeatedly
               (sampler a b)))
  
  proto/Quantile
  (quantile [_ n]
    (+ a
       (* n
          (->quantile a b n)))))
    

  
