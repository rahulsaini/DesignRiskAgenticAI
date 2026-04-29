package com.irispoc.sample.api;
import com.irispoc.sample.model.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api") public class PolicyController {
  @GetMapping("/policies/{policyId}") public Policy getPolicy(@PathVariable String policyId){ return new Policy(policyId,"owner-1"); }
  @PostMapping("/enrolments") public String create(@RequestBody EnrolmentRequest request){ return "created:"+request.callbackUrl(); }
}
