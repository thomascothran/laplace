{:nextjournal.clerk/visibility {:code :hide :result :hide}}
(ns notebooks.queues
  (:require [nextjournal.clerk :as c]
            [kixi.stats.distribution :as kd]))

{::c/visibility {:code :hide :result :show}}
(c/md "
# Queues and what they mean

Let's take a look at some of the counter-intuitive effects queues have on software projects.
")

{::c/visibility {:code :hide :result :show}}
(c/md "
## Loading

We want to see how loading affects cycle times.

")

{::c/visibility {:code :hide :result :hide}}
(def arrival-dist
  (kd/poisson {:lambda 8}))

{::c/visibility {:code :hide :result :hide}}
(def departure-rate
  (kd/exponential {:lambda 7}))
