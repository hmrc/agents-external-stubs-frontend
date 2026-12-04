/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.agentsexternalstubsfrontend.models
import play.api.libs.json.{JsObject, Json, Reads}

case class Records(
  BusinessPartnerRecord: Option[Seq[JsObject]],
  VatCustomerInformationRecord: Option[Seq[JsObject]],
  LegacyAgentRecord: Option[Seq[JsObject]],
  BusinessDetailsRecord: Option[Seq[JsObject]],
  LegacyRelationshipRecord: Option[Seq[JsObject]],
  RelationshipRecord: Option[Seq[JsObject]],
  EmployerAuths: Option[Seq[JsObject]],
  PPTSubscriptionDisplayRecord: Option[Seq[JsObject]],
  CbcSubscriptionRecord: Option[Seq[JsObject]],
  Pillar2Record: Option[Seq[JsObject]],
  SttAgentRecord: Option[Seq[JsObject]]
)

object Records {
  given reads: Reads[Records] = Json.reads[Records]
}
