(ns thomascothran.laplace.queues.simulate
  "Simulate queues.

  Each queue is modelled as follows

  `:queue/name` - the unique name of the queue
  `:queue/servers` - the ids of the servers
  `:queue/waiting-queue` - items waiting to be processed
  `:queue/active-queue` - items actively being processed
  `:queue/departure-queue` - items that have been completed
    and are waiting to be processed by the next step.
  `queue/upstream-queue` (optional) - the name of the upstream
    queue that feeds this queue. Use this or `draw-arrival`, but
    not both
  `queue/draw-arrival` (optional): A function that returns a set
    of arrival items. Use this or `upstream-queue`, but not both.

  Servers are modeled by the following:

  `:server/id` - id of the server
  `:server/active-item` - item the server is working on
  "
  #_(:require [odoyle.rules :as o]))

#_(defn queue-ruleset
    "Get a set of rules for a queue

  Arguments
  ----------
  - `:queue/draw-arrival` - returns the items that have arrived
    and need to be put in either the waiting queue or the active queue
    depending on whether there is capacity
  - `:queue/draw-departures` - returns the items to be placed in the
    departure queue."
    [{:queue/keys [draw-arrival
                   draw-departures
                   draw-throughput
                   capacity-utilization]}]
    (o/ruleset
     {[:what
       [_ :queue.simulator/time t {:then not=}]
       [qid :queue/processing-items processing-items]
       [qid :queue/waiting-items waiting-items]
       :then
       (do (o/insert! qid :queue/departure-queue
                      (draw-departures {:queue/processing-items processing-items}))
           (o/insert! qid :queue/arrivals (draw-arrival)))]}))

#_(defn queue-ruleset
    "Get the set of rules for a queue"
    [_])

