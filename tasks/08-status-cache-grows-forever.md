# 08. Heap grows with every message: the status cache never shrinks

Type: memory leak. Difficulty: medium.

## Context
Heap usage goes up in a straight line and never comes back down after a full GC. A heap dump shows one map holding every message the service has ever seen, including the full text.

## How to investigate
- Send a few thousand messages (a loop with `curl`, or a test).
- `jcmd <pid> GC.class_histogram | head -20` before and after, or take a heap dump with `jcmd <pid> GC.heap_dump /tmp/heap.hprof` and open it in VisualVM or Eclipse MAT.

## Scope
In:
- Decide whether the cache is needed at all. If it is, give it a size or time limit. If not, remove it.
- The map is also used from many request threads at once. Make sure whatever replaces it is safe for that.

Out:
- The stale-status bug in the same area (task 12), unless your change fixes both. Say so if it does.

## Acceptance criteria
- [ ] After sending 10,000 messages, the number of cached entries (or retained heap) is bounded by a configured limit.
- [ ] A test proves the bound.
- [ ] Status lookups for recent messages still work.
- [ ] Your reasoning for keep vs remove is in the commit message.
