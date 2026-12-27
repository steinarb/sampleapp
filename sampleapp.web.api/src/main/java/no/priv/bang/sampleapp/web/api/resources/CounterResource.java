package no.priv.bang.sampleapp.web.api.resources;
/*
 * Copyright 2021-2026 Steinar Bang
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and limitations
 * under the License.
 */

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.InternalServerErrorException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.apache.shiro.authz.annotation.RequiresRoles;
import org.apache.shiro.authz.annotation.RequiresUser;

import no.priv.bang.sampleapp.services.SampleappService;
import no.priv.bang.sampleapp.services.beans.CounterBean;
import no.priv.bang.sampleapp.services.beans.CounterIncrementStepBean;

@Path("counter")
@Produces(MediaType.APPLICATION_JSON)
@RequiresUser
@RequiresRoles("sampleappuser")
public class CounterResource {

    @Inject
    SampleappService sampleapp;

    @GET
    @Path("incrementstep/{username}")
    public CounterIncrementStepBean getCounterIncrementStep(@PathParam("username") String username) {
        return sampleapp
            .getCounterIncrementStep(username)
            .orElseThrow(NotFoundException::new);
    }

    @POST
    @Path("incrementstep")
    @Consumes(MediaType.APPLICATION_JSON)
    public CounterIncrementStepBean updateCounterIncrementStep(CounterIncrementStepBean updateIncrementStep) {
        return sampleapp
            .updateCounterIncrementStep(updateIncrementStep)
            .orElseThrow(InternalServerErrorException::new);
    }

    @GET
    @Path("{username}")
    public CounterBean getCounter(@PathParam("username") String username) {
        return sampleapp
            .getCounter(username)
            .orElseThrow(NotFoundException::new);
    }

    @GET
    @Path("{username}/increment")
    public CounterBean incrementCounter(@PathParam("username") String username) {
        return sampleapp
            .incrementCounter(username)
            .orElseThrow(InternalServerErrorException::new);
    }

    @GET
    @Path("{username}/decrement")
    public CounterBean decrementCounter(@PathParam("username") String username) {
        return sampleapp
            .decrementCounter(username)
            .orElseThrow(InternalServerErrorException::new);
    }

}
