/**
 * 
 */
package com.webmethods.caf.edm;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.StringTokenizer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.commons.fileupload.FileItem;

import com.webmethods.sc.directory.DirectorySystemFactory;
import com.webmethods.sc.directory.IDirectoryPrincipal;
import com.webmethods.sc.directory.IDirectorySession;

import static java.nio.file.StandardCopyOption.*;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.component.select.html.HtmlSelectOne;
import com.webmethods.portal.framework.impl.PortalServlet;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Mike
 * 
 */

@ManagedBean(name = "EdmDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Edm/default", beanType = BeanType.PAGE)
public class EdmDefaultviewView extends	com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this
	 * class is not compatible with old versions. See Sun docs for <a
	 * href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.edm.Edm edm = null;
	private String[] associateinputarray;
	private java.lang.String customClientScriptText;
	private java.lang.String requestOriginalReason;
	private java.lang.String requestResanReason;
	private java.lang.String selectedAttachmentTypeCode;
	private java.lang.String selectedBatchId;
	private java.lang.String selectedDocCode;
	private java.lang.String selectedDocumentName;
	private java.lang.String selectedDocumentTypeCode;
	private java.lang.String selectedDocumentTypeCount;
	private java.lang.String selectedEnvelopeId;
	private java.lang.String selectedObjectId;
	private java.lang.String selectedRequestOriginal;
	private java.lang.String selectedRequestRescan;
	private java.lang.String selectedRowId;
	private java.lang.String selectedSessionYear;
	private java.lang.String selectedViewed;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.adddoceistream_wsd.AddDocEistream_WSC addDocEistream = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.AssociateGetFileFromEistream_WSC associateGetFileFromEistream = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getalllearnersforaprovider_wsd.GetAllLearnersForAProvider_WSC getAllLearnersForAProvider = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.GetCurrentSession_WSC getCurrentSession = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.GetDocType_WSC getDocType = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctypefromdocname_wsd.GetDocTypeFromDocName_WSC getDocTypeFromDocName = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmconfigdata_wsd.GetEDMConfigData_WSC getEDMConfigData = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.GetEdmImages_WSC getEdmImages = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.GetEdmLearnerDetails_WSC getEdmLearnerDetails = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC getFileFromEistream = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getlearnerorproviderlist_wsd.GetLearnerOrProviderList_WSC getLearnerOrProviderList = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistlearnerdetails_wsd.GetPickListLearnerDetails_WSC getPickListLearnerDetails = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.GetPickListProviderDetails_WSC getPickListProviderDetails = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.InsertEDM_WSC insertEDM = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.InsertPickList_WSC insertPickList = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.learnerorprovider_wsd.LearnerOrProvider_WSC learnerOrProvider = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.UpdateEDM_WSC updateEDM = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.Viewed_WSC viewed = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider edmImageDocumentProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider documentTypeAndNameProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAllLearnersForProviderProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider learnerOrProviderListProvider = null;
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private org.apache.commons.fileupload.FileItem attachFileItem = null;

	
	
	/******************************************************************************************************************************
	private static final String[][] VIEWEDWSC_PROPERTY_BINDINGS = new String[][] { {
			"#{viewedWSC.endpointAddress}",
			"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-viewedwsc\"]}" } };
	private static final String[][] ORIGINALREQUESTWSC_PROPERTY_BINDINGS = new String[][] { {
			"#{originalRequestWSC.endpointAddress}",
			"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-originalrequestwsc\"]}" } };
	private static final String[][] REQUESTRESCANWSC_PROPERTY_BINDINGS = new String[][] { {
			"#{requestRescanWSC.endpointAddress}",
			"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-requestrescanwsc\"]}" } };
	private static final String[][] GETFILEFROMEISTREAMWSC_PROPERTY_BINDINGS = new String[][] {	{
			"#{getFileFromEistreamWSC.parameters.downloadFileInput.eistreamUser}",
			"#{facesContext.externalContext.userPrincipal.name}" },
			{"#{getFileFromEistreamWSC.endpointAddress}",
			"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-getfilefromeistreamwsc\"]}" } };
	private static final String[][] UPDATEEDMWSC_PROPERTY_BINDINGS = new String[][] {{ 
		"#{updateEDMWSC.parameters.updateEDM.learner_id_in}", "#{EdmDefaultviewView.edm.reference_id}" },
		{"#{updateEDMWSC.endpointAddress}",
		"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-updateedmwsc\"]}" } };
	private static final String[][] GETDOCTYPEWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{getDocTypeWSC.autoRefresh}", "true" },
			{
					"#{getDocTypeWSC.endpointAddress}",
					"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-getdoctypewsc\"]}" } };
	private static final String[][] GETLEARNERORPROVIDERLISTWSC_PROPERTY_BINDINGS = new String[][] { {
			"#{getLearnerOrProviderListWSC.endpointAddress}",
			"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-getlearnerorproviderlistwsc\"]}" } };
	private static final String[][] GETALLLEARNERSFORAPROVIDERWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{getAllLearnersForAProviderWSC.authCredentials.userName}",
					"Administrator" },
			{ "#{getAllLearnersForAProviderWSC.authCredentials.password}",
					"{DES}vrFIelCdkow=" },
			{
					"#{getAllLearnersForAProviderWSC.endpointAddress}",
					"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-getalllearnersforaproviderwsc\"]}" } };
	private static final String[][] GETDOCTYPEFROMDOCNAMEWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{getDocTypeFromDocNameWSC.autoRefresh}", "false" },
			{
					"#{getDocTypeFromDocNameWSC.endpointAddress}",
					"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-getdoctypefromdocnamewsc\"]}" } };
	private static final String[][] LEARNERORPROVIDERWSC_PROPERTY_BINDINGS = new String[][] {
			{
					"#{learnerorproviderWSC.endpointAddress}",
					"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-learnerorproviderwsc\"]}" },
			{ "#{learnerorproviderWSC.autoRefresh}", "true" },
			{
					"#{learnerorproviderWSC.parameters.learnerorprovider.reference_id_in}",
					"#{EdmDefaultviewView.edm.reference_id}" } };
	private static final String[][] INSERTEDMWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{insertEDMWSC.parameters.insertEDM.learner_id_in}",
					"#{EdmDefaultviewView.edm.reference_id}" },
			{ "#{insertEDMWSC.parameters.insertEDM.object_id_in}",
					"#{EdmDefaultviewView.addDocEistreamWSC.result.objectId}" },
			{ "#{insertEDMWSC.parameters.insertEDM.session_year_in}",
					"#{EdmDefaultviewView.getCurrentSessionWSC.result.currentSession}" },
			{ "#{insertEDMWSC.parameters.insertEDM.filename_in}",
					"#{EdmDefaultviewView.addDocEistreamWSC.result.filename}" },
			{
					"#{insertEDMWSC.endpointAddress}",
					"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-insertedmwsc\"]}" } };
	private static final String[][] ADDDOCEISTREAMWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{addDocEistreamWSC.parameters.addDocEistream.eistreamUser}",
					"#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{addDocEistreamWSC.parameters.addDocEistream.learnerId}",
					"#{EdmDefaultviewView.edm.reference_id}" },
			{ "#{addDocEistreamWSC.parameters.addDocEistream.session}",
					"#{EdmDefaultviewView.getCurrentSessionWSC.result.currentSession}" },
			{
					"#{addDocEistreamWSC.endpointAddress}",
					"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-adddoceistreamwsc\"]}" } };
	private static final String[][] ASSOCIATEGETFILEFROMEISTREAMWSC_PROPERTY_BINDINGS = new String[][] {
			{
					"#{associateGetFileFromEistreamWSC.authCredentials.requiresAuth}",
					"false" },
			{
					"#{associateGetFileFromEistreamWSC.parameters.downloadFileInput.eistreamUser}",
					"#{facesContext.externalContext.userPrincipal.name}" } };
	private static final String[][] GETEDMIMAGESFSWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{getEdmImagesFSWSC.authCredentials.requiresAuth}", "false" },
			{ "#{getEdmImagesFSWSC.parameters.getEdmImagesFS.learner_id_in}",
					"#{EdmDefaultviewView.edm.reference_id}" },
			{ "#{getEdmImagesFSWSC.autoRefresh}", "true" } };
	private static final String[][] INSERTPICKLISTWSC_PROPERTY_BINDINGS = new String[][] { {
			"#{InsertPickListWSC.authCredentials.requiresAuth}", "true" } };
	private static final String[][] GETLEARNERDETAILSWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{getLearnerDetailsWSC.authCredentials.requiresAuth}", "true" },
			{
					"#{getLearnerDetailsWSC.parameters.getLearnerDetails.learner_id_in}",
					"#{EdmDefaultviewView.edm.reference_id}" } };
	private static final String[][] GETEDMLEARNERDETAILSWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{getEdmLearnerDetailsWSC.authCredentials.requiresAuth}", "true" },
			{
					"#{getEdmLearnerDetailsWSC.parameters.getEdmLearnerDetails.learner_id_in}",
					"#{EdmDefaultviewView.edm.reference_id}" } };
	private static final String[][] GETEDMCONFIGDATAWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{getEDMConfigDataWSC.authCredentials.requiresAuth}", "false" },
			{ "#{getEDMConfigDataWSC.autoRefresh}", "true" } };
	private static final String[][] GETPICKLISTLEARNERDETAILSWSC_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] GETPICKLISTPROVIDERDETAILSWSC_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] GETCURRENTSESSIONWSC_PROPERTY_BINDINGS = new String[][] {
			{ "#{getCurrentSessionWSC.authCredentials.requiresAuth}", "false" },
			{ "#{getCurrentSessionWSC.autoRefresh}", "true" },
			{
					"#{getCurrentSessionWSC.endpointAddress}",
					"#{EdmDefaultviewView.edm.integrationServerURL}#{environment[\"wsclient-getcurrentsessionwsc\"]}" } };
	private static final String[][] DOCTYPEACTION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] LISTLEARNERACTION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] LISTPROVIDERACTION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] LEARNERORPROVIDERLISTACTION_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] ASSOCIATEFILEACTION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ALLLEARNERSFORPROVIDERACTION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] EDM_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] REFRESHTABLEACTION_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] GETDOCTYPEACTION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] GETEDMIMAGESRESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{
					"#{getEDMImagesResultProvider.rowType}",
					"com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimageswsd.edmImageDocument" },
			{ "#{getEDMImagesResultProvider.rowVariable}", "result" },
			{ "#{getEDMImagesResultProvider.rowIdBinding}",
					"#{result.object_id}" },
			{ "#{getEDMImagesResultProvider.array}",
					"#{EdmDefaultviewView.getEdmImagesFSWSC.output.result}" }, };
	private static final String[][] REQUESTORIGINALDOCUMENT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REQUESTRESCANDOCUMENT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] EDMIMAGESCONTENTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{edmImagesContentProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimageswsd.edmImageDocument"},
		{"#{edmImagesContentProvider.rowVariable}", "edmImageDocument"},
		{"#{edmImagesContentProvider.rowIdBinding}", "#{edmImageDocument.unique_id}"},
		{"#{edmImagesContentProvider.array}", "#{EdmDefaultviewView.getEDMConfigData.result.edmConfigDataDoc}"},
	};
	**********************************************************************************************************************************/
	
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] DOCUMENTTYPEANDNAMEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{documentTypeAndNameProvider.rowVariable}", "documentTypeAndName"},
		{"#{documentTypeAndNameProvider.valueBinding}", "#{documentTypeAndName.document_type_code}"},
		{"#{documentTypeAndNameProvider.labelBinding}", "#{documentTypeAndName.document_type_name}"},
		{"#{documentTypeAndNameProvider.array}", "#{EdmDefaultviewView.getDocType.result.documentTypeAndName}"},
	};
	private static final String[][] GETALLLEARNERSFORPROVIDERPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{getAllLearnersForProviderProvider.rowVariable}", "getAllLearnersForProvider"},
		{"#{getAllLearnersForProviderProvider.valueBinding}", "#{getAllLearnersForProvider.id}"},
		{"#{getAllLearnersForProviderProvider.labelBinding}", "#{getAllLearnersForProvider.name}"},
		{"#{getAllLearnersForProviderProvider.array}", "#{EdmDefaultviewView.getAllLearnersForAProvider.result.getAllLearnersForProvider}"},
	};
	private static final String[][] LEARNERORPROVIDERLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{learnerOrProviderListProvider.rowVariable}", "learnerOrProviderList"},
		{"#{learnerOrProviderListProvider.valueBinding}", "#{learnerOrProviderList.id}"},
		{"#{learnerOrProviderListProvider.labelBinding}", "#{learnerOrProviderList.name}"},
		{"#{learnerOrProviderListProvider.array}", "#{EdmDefaultviewView.getLearnerOrProviderList.result.learnerOrProviderList}"},
	};
	
	private static final String[][] EDMIMAGEDOCUMENTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{edmImageDocumentProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.edmImageDocument"},
		{"#{edmImageDocumentProvider.rowVariable}", "edmImageDocument"},
		{"#{edmImageDocumentProvider.rowIdBinding}", "#{edmImageDocument.unique_id}"},
		{"#{edmImageDocumentProvider.array}", "#{EdmDefaultviewView.getEdmImages.result.edmImageDocument}"},
	};
	private static final String[][] ADDDOCEISTREAM_PROPERTY_BINDINGS = new String[][] {
		{"#{addDocEistream.authCredentials.requiresAuth}", "true"},
		{"#{addDocEistream.autoRefresh}", "false"},
		{"#{addDocEistream.parameters.addDocEistream.eistreamUser}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{addDocEistream.parameters.addDocEistream.learnerId}", "#{EdmDefaultviewView.edm.reference_id}"},
		{"#{addDocEistream.parameters.addDocEistream.session}", "#{EdmDefaultviewView.getCurrentSession.result.currentSession}"},
		{"#{addDocEistream.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:addDocEIStream_WSD"},
		{"#{addDocEistream.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addDocEistream.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] ASSOCIATEGETFILEFROMEISTREAM_PROPERTY_BINDINGS = new String[][] {
		{"#{associateGetFileFromEistream.authCredentials.requiresAuth}", "true"},
		{"#{associateGetFileFromEistream.autoRefresh}", "false"},
		{"#{associateGetFileFromEistream.parameters.downloadFileInput.eistreamUser}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{associateGetFileFromEistream.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:associateGetFile_WSD"},
		{"#{associateGetFileFromEistream.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{associateGetFileFromEistream.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETALLLEARNERSFORAPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{getAllLearnersForAProvider.authCredentials.requiresAuth}", "true"},
		{"#{getAllLearnersForAProvider.autoRefresh}", "false"},
		{"#{getAllLearnersForAProvider.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getAllLearnersForAProvider.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getAllLearnersForAProvider_WSD"},
		{"#{getAllLearnersForAProvider.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] GETCURRENTSESSION_PROPERTY_BINDINGS = new String[][] {
		{"#{getCurrentSession.authCredentials.requiresAuth}", "true"},
		{"#{getCurrentSession.autoRefresh}", "true"},
		{"#{getCurrentSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCurrentSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCurrentSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getCurrentSession_WSD"},
	};
	private static final String[][] GETDOCTYPE_PROPERTY_BINDINGS = new String[][] {
		{"#{getDocType.authCredentials.requiresAuth}", "true"},
		{"#{getDocType.autoRefresh}", "true"},
		{"#{getDocType.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDocType.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getDocType_WSD"},
		{"#{getDocType.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] GETDOCTYPEFROMDOCNAME_PROPERTY_BINDINGS = new String[][] {
		{"#{getDocTypeFromDocName.authCredentials.requiresAuth}", "true"},
		{"#{getDocTypeFromDocName.autoRefresh}", "false"},
		{"#{getDocTypeFromDocName.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDocTypeFromDocName.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDocTypeFromDocName.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getDocTypeFromDocName_WSD"},
	};
	private static final String[][] GETEDMIMAGES_PROPERTY_BINDINGS = new String[][] {
		{"#{getEdmImages.authCredentials.requiresAuth}", "true"},
		{"#{getEdmImages.parameters.getEdmImagesFS.learner_id_in}", "#{EdmDefaultviewView.edm.reference_id}"},
		{"#{getEdmImages.autoRefresh}", "true"},
		{"#{getEdmImages.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getEdmImages.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:edmImages_WSD"},
		{"#{getEdmImages.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETEDMLEARNERDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getEdmLearnerDetails.authCredentials.requiresAuth}", "true"},
		{"#{getEdmLearnerDetails.autoRefresh}", "true"},
		{"#{getEdmLearnerDetails.parameters.getEdmLearnerDetails.learner_id_in}", "#{EdmDefaultviewView.edm.reference_id}"},
		{"#{getEdmLearnerDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getEdmLearnerDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getEdmLearnerDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getEDMLearnerDetails_WSD"},
	};
	private static final String[][] GETFILEFROMEISTREAM_PROPERTY_BINDINGS = new String[][] {
		{"#{getFileFromEistream.authCredentials.requiresAuth}", "true"},
		{"#{getFileFromEistream.autoRefresh}", "false"},
		{"#{getFileFromEistream.parameters.downloadFileInput.eistreamUser}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{getFileFromEistream.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getFileFromEistream.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getFileFromEIStream_WSD"},
		{"#{getFileFromEistream.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] GETLEARNERORPROVIDERLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getLearnerOrProviderList.authCredentials.requiresAuth}", "true"},
		{"#{getLearnerOrProviderList.autoRefresh}", "false"},
		{"#{getLearnerOrProviderList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getLearnerOrProviderList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getLearnerOrProviderList_WSD"},
		{"#{getLearnerOrProviderList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] GETPICKLISTLEARNERDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getPickListLearnerDetails.authCredentials.requiresAuth}", "true"},
		{"#{getPickListLearnerDetails.autoRefresh}", "false"},
		{"#{getPickListLearnerDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getPickListLearnerDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPickListLearnerDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getPickListLearnerDetails_WSD"},
	};
	private static final String[][] GETPICKLISTPROVIDERDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getPickListProviderDetails.authCredentials.requiresAuth}", "true"},
		{"#{getPickListProviderDetails.autoRefresh}", "false"},
		{"#{getPickListProviderDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getPickListProviderDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPickListProviderDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getPickListProviderDetails_WSD"},
	};
	private static final String[][] INSERTPICKLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{insertPickList.authCredentials.requiresAuth}", "true"},
		{"#{insertPickList.autoRefresh}", "false"},
		{"#{insertPickList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertPickList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertPickList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:insertPickList_WSD"},
	};
	private static final String[][] LEARNERORPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{learnerOrProvider.authCredentials.requiresAuth}", "true"},
		{"#{learnerOrProvider.autoRefresh}", "true"},
		{"#{learnerOrProvider.parameters.learnerorprovider.reference_id_in}", "#{EdmDefaultviewView.edm.reference_id}"},
		{"#{learnerOrProvider.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{learnerOrProvider.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{learnerOrProvider.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:learnerOrProvider_WSD"},
	};
	private static final String[][] UPDATEEDM_PROPERTY_BINDINGS = new String[][] {
		{"#{updateEDM.authCredentials.requiresAuth}", "true"},
		{"#{updateEDM.autoRefresh}", "false"},
		{"#{updateEDM.parameters.updateEDM.learner_id_in}", "#{EdmDefaultviewView.edm.reference_id}"},
		{"#{updateEDM.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateEDM.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateEDM.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:updateEDM_WSD"},
	};
	private static final String[][] VIEWED_PROPERTY_BINDINGS = new String[][] {
		{"#{viewed.authCredentials.requiresAuth}", "true"},
		{"#{viewed.autoRefresh}", "false"},
		{"#{viewed.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{viewed.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:viewed_WSD"},
		{"#{viewed.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] INSERTEDM_PROPERTY_BINDINGS = new String[][] {
		{"#{insertEDM.authCredentials.requiresAuth}", "true"},
		{"#{insertEDM.autoRefresh}", "false"},
		{"#{insertEDM.parameters.insertEDM.learner_id_in}", "#{EdmDefaultviewView.edm.reference_id}"},
		{"#{insertEDM.parameters.insertEDM.session_year_in}", "#{EdmDefaultviewView.getCurrentSession.result.currentSession}"},
		{"#{insertEDM.parameters.insertEDM.filename_in}", "#{EdmDefaultviewView.addDocEistream.result.filename}"},
		{"#{insertEDM.parameters.insertEDM.object_id_in}", "#{EdmDefaultviewView.addDocEistream.result.objectId}"},
		{"#{insertEDM.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertEDM.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:insertEDM_WSD"},
		{"#{insertEDM.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertEDM.parameters.insertEDM.fileExtension}", "#{EdmDefaultviewView.addDocEistream.parameters.addDocEistream.fileExtension}"},
	};
	private static final String[][] GETEDMCONFIGDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{getEDMConfigData.authCredentials.requiresAuth}", "true"},
		{"#{getEDMConfigData.autoRefresh}", "true"},
		{"#{getEDMConfigData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getEDMConfigData_WSD"},
		{"#{getEDMConfigData.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getEDMConfigData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] ATTACHFILEITEM_PROPERTY_BINDINGS = new String[][] {
	};

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null,
					"initialize", true, false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.edm.Edm getEdm() {
		if (edm == null) {
			edm = (com.webmethods.caf.edm.Edm) resolveExpression("#{Edm}");
		}
		return edm;
	}

	public String[] getAssociateinputarray() {

		return associateinputarray;
	}

	public void setAssociateinputarray(String[] associateinputarray) {
		this.associateinputarray = associateinputarray;
	}

	public java.lang.String getCustomClientScriptText() {

		return customClientScriptText; 
	}

	public void setCustomClientScriptText(
			java.lang.String customClientScriptText) {
		this.customClientScriptText = customClientScriptText;

	}

	public void setRequestOriginalReason(java.lang.String requestOriginalReason) {
		this.requestOriginalReason = requestOriginalReason;
	}

	public void setRequestResanReason(java.lang.String requestResanReason) {
		this.requestResanReason = requestResanReason;
	}

	public void setSelectedAttachmentTypeCode(java.lang.String selectedAttachmentTypeCode) {
		this.selectedAttachmentTypeCode = selectedAttachmentTypeCode;
	}

	public void setSelectedBatchId(java.lang.String selectedBatchId) {
		this.selectedBatchId = selectedBatchId;
	}

	public void setSelectedDocCode(java.lang.String selectedDocCode) {
		this.selectedDocCode = selectedDocCode;
	}

	public void setSelectedDocumentName(java.lang.String selectedDocumentName) {
		this.selectedDocumentName = selectedDocumentName;
	}

	public void setSelectedDocumentTypeCode(java.lang.String selectedDocumentTypeCode) {
		this.selectedDocumentTypeCode = selectedDocumentTypeCode;
	}

	public void setSelectedDocumentTypeCount(
			java.lang.String selectedDocumentTypeCount) {
		this.selectedDocumentTypeCount = selectedDocumentTypeCount;
	}

	public void setSelectedEnvelopeId(java.lang.String selectedEnvelopeId) {
		this.selectedEnvelopeId = selectedEnvelopeId;
	}

	public void setSelectedObjectId(java.lang.String selectedObjectId) {
		this.selectedObjectId = selectedObjectId;
	}

	public void setSelectedRequestOriginal(
			java.lang.String selectedRequestOriginal) {
		this.selectedRequestOriginal = selectedRequestOriginal;
	}

	public void setSelectedRequestRescan(java.lang.String selectedRequestRescan) {
		this.selectedRequestRescan = selectedRequestRescan;
	}

	public void setSelectedRowId(java.lang.String selectedRowId) {
		this.selectedRowId = selectedRowId;
	}

	public void setSelectedSessionYear(java.lang.String selectedSessionYear) {
		this.selectedSessionYear = selectedSessionYear;
	}

	public void setSelectedViewed(java.lang.String selectedViewed) {
		this.selectedViewed = selectedViewed;
	}

	public java.lang.String getRequestOriginalReason() {

		return requestOriginalReason;
	}

	public java.lang.String getRequestResanReason() {

		return requestResanReason;
	}

	public java.lang.String getSelectedAttachmentTypeCode() {

		return selectedAttachmentTypeCode;
	}

	public java.lang.String getSelectedDocumentName() {

		return selectedDocumentName;
	}

	public java.lang.String getSelectedDocumentTypeCode() {

		return selectedDocumentTypeCode;
	}

	public java.lang.String getSelectedObjectId() {

		return selectedObjectId;
	}

	public java.lang.String getSelectedRequestOriginal() {

		return selectedRequestOriginal;
	}

	public java.lang.String getSelectedRequestRescan() {

		return selectedRequestRescan;
	}

	public java.lang.String getSelectedRowId() {

		return selectedRowId;
	}

	public java.lang.String getSelectedSessionYear() {

		return selectedSessionYear;
	}

	public java.lang.String getSelectedViewed() {

		return selectedViewed;
	}

	public java.lang.String getSelectedBatchId() {

		return selectedBatchId;
	}

	public java.lang.String getSelectedDocCode() {

		return selectedDocCode;
	}

	public java.lang.String getSelectedDocumentTypeCount() {

		return selectedDocumentTypeCount;
	}

	public java.lang.String getSelectedEnvelopeId() {

		return selectedEnvelopeId;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.adddoceistream_wsd.AddDocEistream_WSC getAddDocEistream()  {
		if (addDocEistream == null) {
		    addDocEistream = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.adddoceistream_wsd.AddDocEistream_WSC)resolveExpression("#{AddDocEistream}");
		}
	
	    resolveDataBinding(ADDDOCEISTREAM_PROPERTY_BINDINGS, addDocEistream, "addDocEistream", false, false);
		return addDocEistream;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.AssociateGetFileFromEistream_WSC getAssociateGetFileFromEistream()  {
		if (associateGetFileFromEistream == null) {
		    associateGetFileFromEistream = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.AssociateGetFileFromEistream_WSC)resolveExpression("#{AssociateGetFileFromEistream}");
		}
	
	    resolveDataBinding(ASSOCIATEGETFILEFROMEISTREAM_PROPERTY_BINDINGS, associateGetFileFromEistream, "associateGetFileFromEistream", false, false);
		return associateGetFileFromEistream;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getalllearnersforaprovider_wsd.GetAllLearnersForAProvider_WSC getGetAllLearnersForAProvider()  {
		if (getAllLearnersForAProvider == null) {
		    getAllLearnersForAProvider = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getalllearnersforaprovider_wsd.GetAllLearnersForAProvider_WSC)resolveExpression("#{GetAllLearnersForAProvider}");
		}
	
	    resolveDataBinding(GETALLLEARNERSFORAPROVIDER_PROPERTY_BINDINGS, getAllLearnersForAProvider, "getAllLearnersForAProvider", false, false);
		return getAllLearnersForAProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.GetCurrentSession_WSC getGetCurrentSession()  {
		if (getCurrentSession == null) {
		    getCurrentSession = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.GetCurrentSession_WSC)resolveExpression("#{GetCurrentSession}");
		}
	
	    resolveDataBinding(GETCURRENTSESSION_PROPERTY_BINDINGS, getCurrentSession, "getCurrentSession", false, false);
		return getCurrentSession;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.GetDocType_WSC getGetDocType()  {
		if (getDocType == null) {
		    getDocType = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.GetDocType_WSC)resolveExpression("#{GetDocType}");
		}
	
	    resolveDataBinding(GETDOCTYPE_PROPERTY_BINDINGS, getDocType, "getDocType", false, false);
		return getDocType;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctypefromdocname_wsd.GetDocTypeFromDocName_WSC getGetDocTypeFromDocName()  {
		if (getDocTypeFromDocName == null) {
		    getDocTypeFromDocName = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctypefromdocname_wsd.GetDocTypeFromDocName_WSC)resolveExpression("#{GetDocTypeFromDocName}");
		}
	
	    resolveDataBinding(GETDOCTYPEFROMDOCNAME_PROPERTY_BINDINGS, getDocTypeFromDocName, "getDocTypeFromDocName", false, false);
		return getDocTypeFromDocName;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmconfigdata_wsd.GetEDMConfigData_WSC getGetEDMConfigData()  {
		if (getEDMConfigData == null) {
		    getEDMConfigData = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmconfigdata_wsd.GetEDMConfigData_WSC)resolveExpression("#{GetEDMConfigData}");
		}
	
	    resolveDataBinding(GETEDMCONFIGDATA_PROPERTY_BINDINGS, getEDMConfigData, "getEDMConfigData", false, false);
		return getEDMConfigData;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.GetEdmImages_WSC getGetEdmImages()  {
		if (getEdmImages == null) {
		    getEdmImages = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.GetEdmImages_WSC)resolveExpression("#{GetEdmImages}");
		}
	
	    resolveDataBinding(GETEDMIMAGES_PROPERTY_BINDINGS, getEdmImages, "getEdmImages", false, false);
		return getEdmImages;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.GetEdmLearnerDetails_WSC getGetEdmLearnerDetails()  {
		if (getEdmLearnerDetails == null) {
		    getEdmLearnerDetails = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.GetEdmLearnerDetails_WSC)resolveExpression("#{GetEdmLearnerDetails}");
		}
	
	    resolveDataBinding(GETEDMLEARNERDETAILS_PROPERTY_BINDINGS, getEdmLearnerDetails, "getEdmLearnerDetails", false, false);
		return getEdmLearnerDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC getGetFileFromEistream()  {
		if (getFileFromEistream == null) {
		    getFileFromEistream = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC)resolveExpression("#{GetFileFromEistream}");
		}
	
	    resolveDataBinding(GETFILEFROMEISTREAM_PROPERTY_BINDINGS, getFileFromEistream, "getFileFromEistream", false, false);
		return getFileFromEistream;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getlearnerorproviderlist_wsd.GetLearnerOrProviderList_WSC getGetLearnerOrProviderList()  {
		if (getLearnerOrProviderList == null) {
		    getLearnerOrProviderList = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getlearnerorproviderlist_wsd.GetLearnerOrProviderList_WSC)resolveExpression("#{GetLearnerOrProviderList}");
		}
	
	    resolveDataBinding(GETLEARNERORPROVIDERLIST_PROPERTY_BINDINGS, getLearnerOrProviderList, "getLearnerOrProviderList", false, false);
		return getLearnerOrProviderList;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistlearnerdetails_wsd.GetPickListLearnerDetails_WSC getGetPickListLearnerDetails()  {
		if (getPickListLearnerDetails == null) {
		    getPickListLearnerDetails = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistlearnerdetails_wsd.GetPickListLearnerDetails_WSC)resolveExpression("#{GetPickListLearnerDetails}");
		}
	
	    resolveDataBinding(GETPICKLISTLEARNERDETAILS_PROPERTY_BINDINGS, getPickListLearnerDetails, "getPickListLearnerDetails", false, false);
		return getPickListLearnerDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.GetPickListProviderDetails_WSC getGetPickListProviderDetails()  {
		if (getPickListProviderDetails == null) {
		    getPickListProviderDetails = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.GetPickListProviderDetails_WSC)resolveExpression("#{GetPickListProviderDetails}");
		}
	
	    resolveDataBinding(GETPICKLISTPROVIDERDETAILS_PROPERTY_BINDINGS, getPickListProviderDetails, "getPickListProviderDetails", false, false);
		return getPickListProviderDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.InsertEDM_WSC getInsertEDM()  {
		if (insertEDM == null) {
		    insertEDM = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.InsertEDM_WSC)resolveExpression("#{InsertEDM}");
		}
	
	    resolveDataBinding(INSERTEDM_PROPERTY_BINDINGS, insertEDM, "insertEDM", false, false);
		return insertEDM;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.InsertPickList_WSC getInsertPickList()  {
		if (insertPickList == null) {
		    insertPickList = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.InsertPickList_WSC)resolveExpression("#{InsertPickList}");
		}
	
	    resolveDataBinding(INSERTPICKLIST_PROPERTY_BINDINGS, insertPickList, "insertPickList", false, false);
		return insertPickList;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.learnerorprovider_wsd.LearnerOrProvider_WSC getLearnerOrProvider()  {
		if (learnerOrProvider == null) {
		    learnerOrProvider = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.learnerorprovider_wsd.LearnerOrProvider_WSC)resolveExpression("#{LearnerOrProvider}");
		}
	
	    resolveDataBinding(LEARNERORPROVIDER_PROPERTY_BINDINGS, learnerOrProvider, "learnerOrProvider", false, false);
		return learnerOrProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.UpdateEDM_WSC getUpdateEDM()  {
		if (updateEDM == null) {
		    updateEDM = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.UpdateEDM_WSC)resolveExpression("#{UpdateEDM}");
		}
	
	    resolveDataBinding(UPDATEEDM_PROPERTY_BINDINGS, updateEDM, "updateEDM", false, false);
		return updateEDM;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.Viewed_WSC getViewed()  {
		if (viewed == null) {
		    viewed = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.Viewed_WSC)resolveExpression("#{Viewed}");
		}
	
	    resolveDataBinding(VIEWED_PROPERTY_BINDINGS, viewed, "viewed", false, false);
		return viewed;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getEdmImageDocumentProvider()  {
		if (edmImageDocumentProvider == null) {
		    edmImageDocumentProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{EdmImageDocumentProvider}");
		}
	
	    resolveDataBinding(EDMIMAGEDOCUMENTPROVIDER_PROPERTY_BINDINGS, edmImageDocumentProvider, "edmImageDocumentProvider", false, false);
		return edmImageDocumentProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDocumentTypeAndNameProvider() {
		if (documentTypeAndNameProvider == null) {
			documentTypeAndNameProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DocumentTypeAndNameProvider}");
		}

		resolveDataBinding(DOCUMENTTYPEANDNAMEPROVIDER_PROPERTY_BINDINGS, documentTypeAndNameProvider, "documentTypeAndNameProvider", false, false);
		return documentTypeAndNameProvider;
	}

	public void setDocumentTypeAndNameProvider(
			com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider documentTypeAndNameProvider) {
		this.documentTypeAndNameProvider = documentTypeAndNameProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getGetAllLearnersForProviderProvider() {
		if (getAllLearnersForProviderProvider == null) {
			getAllLearnersForProviderProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{GetAllLearnersForProviderProvider}");
		}

		resolveDataBinding(GETALLLEARNERSFORPROVIDERPROVIDER_PROPERTY_BINDINGS,	getAllLearnersForProviderProvider, "getAllLearnersForProviderProvider", false, false);
		return getAllLearnersForProviderProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getLearnerOrProviderListProvider() {
		if (learnerOrProviderListProvider == null) {
			learnerOrProviderListProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{LearnerOrProviderListProvider}");
		}

		resolveDataBinding(LEARNERORPROVIDERLISTPROVIDER_PROPERTY_BINDINGS,	learnerOrProviderListProvider, "learnerOrProviderListProvider",	false, false);
		return learnerOrProviderListProvider;
	}
	
	public org.apache.commons.fileupload.FileItem getAttachFileItem()  {
		if (attachFileItem == null) {
			log("You must select a file to attach (attachFileItem == null)");
		}
	
	    resolveDataBinding(ATTACHFILEITEM_PROPERTY_BINDINGS, attachFileItem, "attachFileItem", false, false);
		return attachFileItem;
	}

	public void setAttachFileItem(org.apache.commons.fileupload.FileItem attachFileItem)  {
		this.attachFileItem = attachFileItem;
	}

	public String allLearnersForProviderAction() {
		this.getGetAllLearnersForAProvider().refresh();
		return null;
	}

	public String associateFileAction() {
		clearSelectedTableRowItem();

		// Get the file from Eistream
		// This will create a file on the shared drive location : the filename
		// will include the object id in order to make the file
		// specific to the learner : i.e. this is default behaviour for
		// getDocEistream for when it is used to view documents.
		// Have created another WSC to do this specifically for associate :
		// getAssociateGetFileFromEistreamWSC that does not add the object id
		String documentTypeCodeName = this.selectedDocumentTypeCode;
		this.getAssociateGetFileFromEistream().getParameters().getDownloadFileInput().setObjectId(this.selectedObjectId);
		this.getAssociateGetFileFromEistream().getParameters().getDownloadFileInput().setAttachment_type_code(this.selectedAttachmentTypeCode);
		this.getAssociateGetFileFromEistream().getParameters().getDownloadFileInput().setDocumentName(this.selectedDocumentName);
		this.getAssociateGetFileFromEistream().refresh();
		
		String reply = this.getAssociateGetFileFromEistream().getResult().getOutputDocument().getActionStatus();

		if (reply.equals("true")) {
			this.getGetCurrentSession().refresh();
			String currentsession = this.getGetCurrentSession().getResult().getCurrentSession();

			// Insert the document into Eistream for the selected
			// learners/providers
			// Set the parameters
			String userfilename = this.getAssociateGetFileFromEistream().getResult().getOutputDocument().getUserfilename();
			// S:\\PTFGDEV1\\edm_documents\\user\\Tmp-97_doc.doc
			
			StringTokenizer st = new StringTokenizer(userfilename, "\\");
			String file = null;
			while (st.hasMoreTokens()) {
				file = st.nextToken();
			}
			/* Old code for previous file path
			st.nextToken();
			st.nextToken();
			st.nextToken();
			st.nextToken();
			String file = st.nextToken();
			*/
			
			StringTokenizer st2 = new StringTokenizer(file, ".");
			String filename = st2.nextToken();
			String fileextension = st2.nextToken();
			this.getAddDocEistream().getParameters().getAddDocEistream().setFileExtension(fileextension);

			// Need to remove the object id in the filename added by
			// getDocEistream() so that the filename is correct when added
			// to a learners record : HOWEVER the original filename created by
			// getDocEistream must be used to reference the actual
			// file to be loaded.
			// Not required now that new WSC is being used.

			// String searchString = "_"+this.selectedObjectId;
			// int firstPos = filename.indexOf(searchString);
			// filename = filename.substring(0, firstPos);

			this.getAddDocEistream().getParameters().getAddDocEistream().setFileName(filename);
			String myrefid = "00000000";
			try {
				myrefid = edm.getReference_id();
			} catch (Exception e) {

			}

			// String to be built up with usernames and new object ids to be
			// used in the confirmation
			String confirmationtext = "";

			Boolean isSuccess = true;
			
			// Manage the input array
			//String[] inputarray = getAssociateinputarray();
			//int i = 0;
			//while (i < inputarray.length) {
			
			//now only adding to one record at a time so do not need an array
			
			String input = getAssociateSearchLearnerIdInput();
			
				// Don't add image record to calling id.
			if (!input.equalsIgnoreCase(myrefid)) {
					this.getAddDocEistream().getParameters().getAddDocEistream().setLearnerId(input);
					this.getAddDocEistream().getParameters().getAddDocEistream().setSession(currentsession);
					this.getAddDocEistream().refresh();

					if (this.getAddDocEistream().getResult().getObjectId() == null) {
						isSuccess=false;
						log("Object ID was null, associate failed");
						//break;
					} 
						
					if (isSuccess) {
						// Insert the record into ila500_edm_images
						// SET INPUT PARAMETERS FOR ADDING EACH TO EDM IMAGES
						// doc type same as original selected
						this.getGetDocTypeFromDocName().getParameters().getGetDocTypeFromDocName().setDocument_name_in(documentTypeCodeName);
						this.getGetDocTypeFromDocName().refresh();
						String documentTypeCode = this.getGetDocTypeFromDocName().getResult().getDocument_type_code_out();
						this.getInsertEDM().getParameters().getInsertEDM().setDocument_type_code_in(documentTypeCode);
						this.getInsertEDM().getParameters().getInsertEDM().setFilename_in(filename);
						this.getInsertEDM().getParameters().getInsertEDM().setFileExtension(fileextension.toUpperCase());
						this.getInsertEDM().getParameters().getInsertEDM().setLearner_id_in(input);
						this.getInsertEDM().getParameters().getInsertEDM().setObject_id_in(this.getAddDocEistream().getResult().getObjectId());
						this.getInsertEDM().getParameters().getInsertEDM().setSession_year_in(currentsession);
						this.getInsertEDM().refresh();
						// Don't need to refresh the table for this learner/provider
						// as we are adding records to other learners/providers
						// records
						// getGetEDMWSC().refresh();
	
						confirmationtext = confirmationtext
							+ "\\nAssociated with learner : " + input
							+ " New object id : " + this.getAddDocEistream().getResult().getObjectId()
							+ ".\\n";
						
						confirmationMessage = confirmationMessage + "saas_Steps_createnewobject('EDM','Associate File Action Successfully Completed For "
								+ this.selectedDocumentName + "\\n\\n" + confirmationtext
								+ "','success');";
					}

				//i++;
			}
			
			// Reset all of the controls used in the associate modal dialog
			// boxes
			com.webmethods.caf.faces.component.select.html.HtmlSelectOne a = (com.webmethods.caf.faces.component.select.html.HtmlSelectOne) findComponentInRoot("edmForm:associatecheckbox");
			a.setValue("");
			com.webmethods.caf.faces.component.standard.HtmlInputText b = (com.webmethods.caf.faces.component.standard.HtmlInputText) findComponentInRoot("edmForm:learnersearchtext1input");
			b.setValue("");
			com.webmethods.caf.faces.component.standard.HtmlInputText c = (com.webmethods.caf.faces.component.standard.HtmlInputText) findComponentInRoot("edmForm:learnersearchtext2input");
			c.setValue("");
			com.webmethods.caf.faces.component.standard.HtmlInputText d = (com.webmethods.caf.faces.component.standard.HtmlInputText) findComponentInRoot("edmForm:providersearchtext1input");
			d.setValue("");
			com.webmethods.caf.faces.component.select.SelectMany e = (com.webmethods.caf.faces.component.select.SelectMany) findComponentInRoot("edmForm:resultswapbox");
			e.setValue("");
			com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox f = (com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox) findComponentInRoot("edmForm:alllearnersselect");
			f.setValue("");
			com.webmethods.caf.faces.component.select.SelectMany g = (com.webmethods.caf.faces.component.select.SelectMany) findComponentInRoot("edmForm:resultswapbox2");
			g.setValue("");

			// Delete files in local folder
			deletePreviousFiles(filename);
			
		} else {
			setCustomClientScriptText("CAF.Dialog.alert('Error retrieving file from EDM!')");
		}

		return null;

	}

	public String attachNewFile() { 
		FileItem fileItem = getAttachFileItem();
		if (fileItem != null && !fileItem.getName().isEmpty()) {
			String destination = this.getGetEDMConfigData().getResult().getEdmConfigDataDoc().getEdm_server_path()
					+ this.getFacesContext().getExternalContext().getUserPrincipal().getName().toLowerCase() + "/" + fileItem.getName();

			this.copyFile(fileItem, destination);
			// Delete previous files in folder except for this one
			deletePreviousFiles(fileItem.getName());

			this.getAddDocEistream().refresh();
			this.getInsertEDM().refresh();
			this.getGetEdmImages().refresh();

		} else {
			setCustomClientScriptText("CAF.Dialog.alert('Error writing file to EDM! Attached file is null')");
		}
		return null;
	}

	public String docTypeAction() {
		log("----doctypeaction");
		this.getGetDocType().getParameters().getGetDocType().setFile_ext_in(this.selectedAttachmentTypeCode);
		this.getGetDocType().refresh();
		return null;
	}

	public String learnerOrProviderListAction() {
		this.getGetLearnerOrProviderList().refresh();
		return null;
	}

	public String loadFileAction() {
		clearSelectedTableRowItem();
		String reqRescan = this.selectedRequestRescan;
		if (!reqRescan.equalsIgnoreCase("Y")) {
			
			// Delete previous files in folder
			deletePreviousFiles(this.selectedDocumentName);
			
			// Get file from EiStream for viewing
			this.getGetFileFromEistream().getParameters().getDownloadFileInput().setObjectId(this.selectedObjectId);
			this.getGetFileFromEistream().getParameters().getDownloadFileInput().setAttachment_type_code(this.selectedAttachmentTypeCode);
			this.getGetFileFromEistream().getParameters().getDownloadFileInput().setDocumentName(this.selectedDocumentName);
			this.getGetFileFromEistream().refresh();
			String reply = this.getGetFileFromEistream().getResult().getOutputDocument().getActionStatus();
			if (reply.equals("true")) {
				setCustomClientScriptText(

				"\n if(\""
						+ this.selectedAttachmentTypeCode.toLowerCase()
						+ "\"==\"tiff\") {"
						+

						"\n\ttop.consoleRef=window.open(\'\',\"\", \"width=710 , height=320 , menubar=0 , toolbar=0 , status=0 , scrollbars=0 , resizable=1\")"
						+

						"\ntop.consoleRef.document.writeln(\'<html><head><title>EDM File "
						+ this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename()
						+ "</title></head>"
						+ "<body>"
						+ "<object id=\"tiffobj0\" width=700 height=300 classid=\"CLSID:106E49CF-797A-11D2-81A2-00E02C015623\"><param name=src value=\""
						+ this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename()
						+ "\">"
						+ "<param name=\"toolbaritems\" value=\",,,,,,_,ZO,PA,_,BF,FW,FH,FS,SS,_,O4,O1,O2,O3,O6,O5,_,SM,NE,_,PG,PP,NP,_,ME,\">"
						+ "<param name=\"access\" value=\"1278\">"
						+ "<embed id=\"tiffemb0\" src=\""
						+ this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename()
						+ "\" type=\"image/tiff\" toolbaritems=\",,,,,,_,ZO,PA,_,BF,FW,FH,FS,SS,_,O4,O1,O2,O3,O6,O5,_,SM,NE,_,PG,PP,NP,_,ME,\" access=1278 width=700 height=300></object>"
						+ "<form><input type=\"button\" value=\"Close Window\" onClick=\"window.close()\"></form>"
						+ "</body></html>\');"
						+ "\n\ttop.consoleRef.document.close();"
						+ "}\n"
						+

						"\ntry {\n"
						+

						"\n if(\""
						+ this.selectedAttachmentTypeCode.toLowerCase()	+ "\"==\"doc\" || \"" 
						+ this.selectedAttachmentTypeCode.toLowerCase() + "\"==\"docx\") {"
						+ "\tvar objWord; \n"
						+ "\tobjWord = new ActiveXObject('Word.Application');\n"
						+ "\tobjWord.visible = true;\n"
						+ "\tobjWord.Documents.Open('"
						+ this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename()
						+ "');\n"
						+ "}\n"
						
						+ "\n if(\""
						+ this.selectedAttachmentTypeCode.toLowerCase()	+ "\"==\"xls\" || \"" 
						+ this.selectedAttachmentTypeCode.toLowerCase() + "\"==\"xlsx\") {"
						+ "\tvar ExcelApp; \n"
						+ "\tExcelApp = new ActiveXObject('Excel.Application');\n"
						+ "\tExcelApp.visible = true;\n"
						+ "\tExcelApp.Workbooks.Open('"
						+ this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename()
						+ "');\n"

						+ "}\n"
						+

						"\n if(\""
						+ this.selectedAttachmentTypeCode.toLowerCase()
						+ "\"==\"msg\") {"
						+

						"\tvar OutlookApp; \n"
						+ "\tvar Message; \n"
						+ "\tOutlookApp = new ActiveXObject('Outlook.Application');\n"
						+ "\tMessage = OutlookApp.CreateItemFromTemplate('"
						+ this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename()
						+ "');\n"
						+ "\tMessage.display();"
						+

						"}\n"
						+

						"\n if(\""
						+ this.selectedAttachmentTypeCode.toLowerCase()
						+ "\"==\"pdf\") {"
						+

						"\n\ttop.consoleRef=window.open(\""
						+ this.getGetFileFromEistream().getResult().getOutputDocument().getUserfilename()
						+ "\",\""
						+ "\",485,550)"
						+ "}\n"
						+ "}\n"
						+ "catch( e ) {\n"
						+ "CAF.Dialog.alert('Error occurred while attempting to loading the file to application.'+e.toString())\n"
						+ "}\n");
				String viewed = this.selectedViewed;
				if (viewed.equalsIgnoreCase("N")) {
					this.getViewed().getParameters().getViewed().setObject_id_in(this.selectedObjectId);
					this.getViewed().getParameters().getViewed().setDocument_type_code_in(this.selectedDocCode);
					this.getViewed().refresh();
					this.getGetEdmImages().refresh();
				}
				
				
			} else {

			}

		}
		return null;

	}
	
	public String updateEDM() {
		clearSelectedTableRowItem();
		this.getUpdateEDM().refresh();
		this.getGetEdmImages().refresh();
		return null;
	}

	public String requestOriginalDocument() {
		clearSelectedTableRowItem();
	
		String learnerId = "";
		try {
			learnerId = this.edm.getReference_id();
		} catch (Exception learnerIdException) {
	
		}
	
		String idString = "";
	
		this.getLearnerOrProvider().getParameters().getLearnerorprovider().setReference_id_in(learnerId);
		this.getLearnerOrProvider().refresh();
		String learnerOrProvider = this.getLearnerOrProvider().getResult().getLearnerorproviderflag();
		if (learnerOrProvider.equalsIgnoreCase("l")) {
			this.getGetPickListLearnerDetails().getParameters().getGetPickListLearnerDetails().setLearner_id_in(learnerId);
			this.getGetPickListLearnerDetails().refresh();
			idString = " : Learner id = " + learnerId
					+ " Name = " + this.getGetPickListLearnerDetails().getResult().getLearner_forenames()
					+ " " + this.getGetPickListLearnerDetails().getResult().getLearner_surname();
		} else if (learnerOrProvider.equalsIgnoreCase("p")) {
			this.getGetPickListProviderDetails().getParameters().getGetPickListProviderDetails().setProvider_id_in(learnerId);
			this.getGetPickListProviderDetails().refresh();
			idString = " : Provider id = "	+ learnerId
					+ " Name = " + this.getGetPickListProviderDetails().getResult().getProvider_name();
		}
	
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryPrincipal user = ids.lookupPrincipalByName(this.getFacesContext().getExternalContext().getUserPrincipal()
				.getName(), IDirectoryPrincipal.TYPE_USER);
		String logonUserName = user.getAttribute("FIRSTNAME").toString() + " " + user.getAttribute("LASTNAME").toString();
	
		getGetPickListLearnerDetails().refresh();
	
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setPick_type_code("IE");
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setBatch_id(this.selectedBatchId);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setEnvelope_id(this.selectedEnvelopeId);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setDocument_type_code(
						this.selectedDocCode);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setDocument_type_count(
						this.selectedDocumentTypeCount);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setCw_req("SGAS");
		// this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setStud_ref_no(learnerId);
		// this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setSlc_reference_no("");
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setStud_surname(
						this.getGetEdmLearnerDetails().getResult().getLearner_surname());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setPost_code(
						this.getGetEdmLearnerDetails().getResult().getLearner_postcode());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setAddr_l1(
						this.getGetEdmLearnerDetails().getResult().getLearner_addr_l1());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setInst_name(
						this.getGetEdmLearnerDetails().getResult().getLearner_inst_name());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setCourse_name(
						this.getGetEdmLearnerDetails().getResult().getLearner_course_name());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setError_text(
						"ILA500 : Requestor = " + logonUserName + idString	+ " : Document Type = "
								+ this.selectedDocumentTypeCode	+ " : Reason = " + this.requestResanReason);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setObject_id(this.selectedObjectId);
		this.getInsertPickList().refresh();
		this.getGetEdmImages().refresh();
	
		return null;
	}

	public String requestRescanDocument() {
		clearSelectedTableRowItem();
	
		String learnerId = "";
		try {
			learnerId = this.edm.getReference_id();
		} catch (Exception learnerIdException) {
	
		}
	
		String idString = "";
	
		this.getLearnerOrProvider().getParameters().getLearnerorprovider().setReference_id_in(learnerId);
		this.getLearnerOrProvider().refresh();
		String learnerOrProvider = this.getLearnerOrProvider().getResult().getLearnerorproviderflag();
		if (learnerOrProvider.equalsIgnoreCase("l")) {
			this.getGetPickListLearnerDetails().getParameters().getGetPickListLearnerDetails().setLearner_id_in(learnerId);
			this.getGetPickListLearnerDetails().refresh();
			idString = " : Learner id = " + learnerId
					+ " Name = " + this.getGetPickListLearnerDetails().getResult().getLearner_forenames()
					+ " " + this.getGetPickListLearnerDetails().getResult().getLearner_surname();
		} else if (learnerOrProvider.equalsIgnoreCase("p")) {
			this.getGetPickListProviderDetails().getParameters().getGetPickListProviderDetails().setProvider_id_in(learnerId);
			this.getGetPickListProviderDetails().refresh();
			idString = " : Provider id = "	+ learnerId
					+ " Name = " + this.getGetPickListProviderDetails().getResult().getProvider_name();
		}
	
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryPrincipal user = ids.lookupPrincipalByName(this.getFacesContext().getExternalContext().getUserPrincipal()
				.getName(), IDirectoryPrincipal.TYPE_USER);
		String logonUserName = user.getAttribute("FIRSTNAME").toString() + " " + user.getAttribute("LASTNAME").toString();
	
		this.getGetEdmLearnerDetails().refresh();
	
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setPick_type_code("IS");
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setBatch_id(this.selectedBatchId);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setEnvelope_id(this.selectedEnvelopeId);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setDocument_type_code(this.selectedDocCode);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setDocument_type_count(
						this.selectedDocumentTypeCount);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setCw_req("SGAS");
		// this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setStud_ref_no(learnerId);
		// this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setSlc_reference_no("");
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setStud_surname(
						this.getGetEdmLearnerDetails().getResult().getLearner_surname());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setPost_code(
						this.getGetEdmLearnerDetails().getResult().getLearner_postcode());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setAddr_l1(
						this.getGetEdmLearnerDetails().getResult().getLearner_addr_l1());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setInst_name(
						this.getGetEdmLearnerDetails().getResult().getLearner_inst_name());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setCourse_name(
						this.getGetEdmLearnerDetails().getResult().getLearner_course_name());
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setError_text(
						"ILA500 : Requestor = " + logonUserName + idString
								+ " : Document Type = "	+ this.selectedDocumentTypeCode
								+ " : Reason = " + this.requestResanReason);
		this.getInsertPickList().getParameters().getInsertPickList().getInsertPickListDoc().setObject_id(this.selectedObjectId);
		this.getInsertPickList().refresh();
		this.getGetEdmImages().refresh();
	
		return null;
	}

	// Before the response is rendered , check the output of the services for
	// errors and populate the javascript accordingly
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		StringBuffer sb = new StringBuffer();

		// GetEDM service
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.GetEdmImages_WSC a = this.getGetEdmImages();
		if (a != null && a.getResult().getError_boolean() != null
				&& a.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetEDM Error: "
					+ cleanIsReturnString(a.getResult().getError_text())
					+ "','error');");
			a.getResult().setError_boolean("");
		}

		// InsertEDM service
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.InsertEDM_WSC b = this.getInsertEDM();
		if (b != null && b.getResult().getGenericInsUpdDelDoc().getError_boolean() != null
				&& b.getResult().getGenericInsUpdDelDoc().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: InsertEDM Error: "
					+ cleanIsReturnString(b.getResult()	.getGenericInsUpdDelDoc().getError_text())
					+ "','error');");
			b.getResult().getGenericInsUpdDelDoc().setError_boolean("");
		}

		// Viewed service
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.Viewed_WSC c = this.getViewed();
		if (c != null && c.getResult().getGenericInsUpdDelDoc().getError_boolean() != null
				&& c.getResult().getGenericInsUpdDelDoc().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: Viewed Error: "
					+ cleanIsReturnString(c.getResult().getGenericInsUpdDelDoc().getError_text())
					+ "','error');");
			c.getResult().getGenericInsUpdDelDoc().setError_boolean("");
		}

		// getFileFromEistream service
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getfilefromeistream_wsd.GetFileFromEistream_WSC f = this.getGetFileFromEistream();
		if (f != null && f.getResult().getError_boolean() != null
				&& f.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: getFileFromEistream Error: "
					+ cleanIsReturnString(f.getResult().getError_text())
					+ "','error');");
			f.getResult().setError_boolean("");
		}

		// getAddDocEistream service
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.adddoceistream_wsd.AddDocEistream_WSC g = this.getAddDocEistream();
		if (g != null && g.getResult().getError_boolean() != null
				&& g.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: getAddDocEistream Error: "
					+ cleanIsReturnString(g.getResult().getError_text())
					+ "','error');");
			g.getResult().setError_boolean("");
		}

		// UpdateEDM service
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.UpdateEDM_WSC h = this.getUpdateEDM();
		if (h != null && h.getResult().getGenericInsUpdDelDocument().getError_boolean() != null
				&& h.getResult().getGenericInsUpdDelDocument().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: UpdateEDM Error: "
					+ cleanIsReturnString(h.getResult().getGenericInsUpdDelDocument().getError_text()) + "','error');");
			h.getResult().getGenericInsUpdDelDocument().setError_boolean("");
		}

		// GetDocType service
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.GetDocType_WSC i = this.getGetDocType();
		if (i != null && i.getResult().getError_boolean() != null && i.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetDocType Error: "
					+ cleanIsReturnString(i.getResult().getError_text())
					+ "','error');");
			i.getResult().setError_boolean("");
		}

		// LearnerOrProviderFlag
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.learnerorprovider_wsd.LearnerOrProvider_WSC j = this.getLearnerOrProvider();
		if (j != null && j.getResult().getError_boolean() != null && j.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetLearnerOrProviderFlag Error: "
					+ cleanIsReturnString(j.getResult().getError_text())
					+ "','error');");
			j.getResult().setError_boolean("");
		}

		// InsertPickList - Rescan / Request Original
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.InsertPickList_WSC k = this.getInsertPickList();
		if (k != null && k.getResult().getError_boolean() != null && k.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: InsertPickList Error: "
					+ cleanIsReturnString(k.getResult().getError_text())
					+ "','error');");
			k.getResult().setError_boolean("");
		}

		// getEdmLearnerDetails
		com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.GetEdmLearnerDetails_WSC l = this.getGetEdmLearnerDetails();
		if (l != null && l.getResult().getError_boolean() != null && l.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('EDM','There Has Been An Error With A Service Used By This Portlet. \\nService Name: getEdmLearnerDetails Error: "
					+ cleanIsReturnString(l.getResult().getError_text())
					+ "','error');");
			l.getResult().setError_boolean("");
		}
		
		//initialise student enquiry services
		this.getGetDDEnquiryOptions().refresh();
		this.getGetEnquiriesByLearnerId().refresh();
		this.getGetCurrentSession().refresh();
	    this.getGetDDEnquirySession().refresh();
	    this.isEnquiryViewed = false;
		

		// Add error messages built up in string buffer to global variable
		errorMessage = errorMessage + sb.toString();
		
		// Collect all the modal dialog global strings : confirmation,
		// information, success & error and pass into method to set client side
		// script
		this.setJavascriptMessage(confirmationMessage + informationMessage	+ warningMessage + errorMessage);

		//boolean edmUser = isUserInRole("SPTEDMUserSR"); CR-169
		boolean ilaUser = isUserInRole("SPTILAUserSR");
		boolean allFin = isUserInRole("SPTFinSR");
		String lOrP;
		if (this.getLearnerOrProvider().getResult().getLearnerorproviderflag() == null) {
			lOrP = "L";
		} else {
			lOrP = this.getLearnerOrProvider().getResult().getLearnerorproviderflag();
		}

		// Panel containing script to display all buttons
		com.webmethods.caf.faces.component.standard.HtmlPanelGroup bp1 = (com.webmethods.caf.faces.component.standard.HtmlPanelGroup) findComponentInRoot("edmForm:securityrolebp1");
		// Panel containing all buttons except view document
		com.webmethods.caf.faces.component.standard.HtmlPanelGroup bp2 = (com.webmethods.caf.faces.component.standard.HtmlPanelGroup) findComponentInRoot("edmForm:securityrolebp2");
		// Panel containing script to display view document button only
		com.webmethods.caf.faces.component.standard.HtmlPanelGroup bp3 = (com.webmethods.caf.faces.component.standard.HtmlPanelGroup) findComponentInRoot("edmForm:securityrolebp3");

		// Read Only Conditions
		// edmuser and P or L
		// CR-169 Permissions for EDM & ILA should be the same - remove condition 1
		//boolean condition1 = (edmUser == true);
		// P and ilauser
		boolean condition2 = ((lOrP.equalsIgnoreCase("P")) && (ilaUser == true));
		// L and finuser or fintlead
		boolean condition3 = ((lOrP.equalsIgnoreCase("L")) && (allFin == true));

		if (condition2 || condition3) {
			// Read Only
			bp1.setRendered(false);
			bp2.setRendered(false);
			bp3.setRendered(true);
		} else {
			String editMode = null;
			try {
				editMode = edm.getEditMode();
			} catch (Exception editModeException) {
				editMode = "false";
			}
			if (editMode.equalsIgnoreCase("true")) {
				// Updateable
				bp1.setRendered(true);
				bp2.setRendered(true);
				bp3.setRendered(false);
			} else {
				bp1.setRendered(false);
				bp2.setRendered(false);
				bp3.setRendered(true);
			}
		}

	}

	protected void afterRenderResponse() {
		super.afterRenderResponse();
		// After the response is rendered ..,
		// reset the value of the custom client script text
		setCustomClientScriptText("");
		// reset the value of the error script
		resetJavascriptMessage();
		// reset the values of the modal dialog global variables
		confirmationMessage = "";
		informationMessage = "";
		warningMessage = "";
		errorMessage = "";
	}

	// Method for standard services
	private String setJavascriptMessage(String errortext) {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput) findComponentInRoot("edmForm:errorscript");
		errorscript.setValue(errortext);
		return null;
	}

	// Method to reset script block
	private String resetJavascriptMessage() {
		// Reset the server side representation of the client side control to
		// avoid displayed messages being shown again
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput) findComponentInRoot("edmForm:errorscript");
		errorscript.setValue("");
		// Reset the global variables before the next server side call to avoid
		// displayed messages being displayed again.
		return null;
	}

	//@SuppressWarnings("unchecked")
	private void clearSelectedTableRowItem() {
		com.webmethods.caf.faces.data.object.SelectableListTableContentProvider a = this.getEdmImageDocumentProvider();
		Collection<com.webmethods.caf.faces.data.object.SelectableListTableContentProvider> c = new ArrayList<com.webmethods.caf.faces.data.object.SelectableListTableContentProvider>();
		a.setRowSelectedIds(c);
	}

	private String cleanIsReturnString(String inString) {
		// Firstly find and replace non printing characters : ASCII 0-31
		int i = inString.length();
		int j = 0;
		while (j < i) {
			int asciiVal = (int) inString.charAt(j);
			if (asciiVal >= 0 && asciiVal <= 31) {
				if (j == 0) {
					// If its the first character : do not simply drop as this
					// will change the length of the string
					inString = " " + inString.substring(1);
				} else if (j == i - 1) {
					// If its the last character : do not simply drop as this
					// will change the length of the string
					inString = inString.substring(0, i - 1) + " ";
				} else {
					// If its any other character
					inString = inString.substring(0, j) + " "
							+ inString.substring(j + 1);
				}
			}
			j++;
		}
	
		// Replace problem characters
		// Do this one first so you dont replace the & in the entity references
		inString = inString.replace("&", "&amp;");
		inString = inString.replace("'", "&quot;");
		inString = inString.replace("<", "&lt;");
		inString = inString.replace(">", "&gt;");
		inString = inString.replace("\"", "&quot;");
	
		String outString = inString;
		return outString;
	
	}

	
	/**
	 * Getter method for the control with id='edmForm:documenttypecodeselect'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getDocumenttypecodeselect_1()  {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne)findComponentInRoot("edmForm:documenttypecodeselect");
	}

	/**
	 * Getter method for the control with id='edmForm:associatecheckbox'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getAssociatecheckbox_1()  {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne)findComponentInRoot("edmForm:associatecheckbox");
	}

	/**
	 * Getter method for the control with id='edmForm:learnersearchtext1input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnersearchtext1input_1()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:learnersearchtext1input");
	}

	/**
	 * Getter method for the control with id='edmForm:learnersearchtext2input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnersearchtext2input_1()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:learnersearchtext2input");
	}

	/**
	 * Getter method for the control with id='edmForm:providersearchtext1input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getProvidersearchtext1input_1()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:providersearchtext1input");
	}

	/**
	 * Getter method for the control with id='edmForm:resultswapbox'
	 */
	public com.webmethods.caf.faces.component.select.SelectMany getResultswapbox_1()  {
		return (com.webmethods.caf.faces.component.select.SelectMany)findComponentInRoot("edmForm:resultswapbox");
	}

	/**
	 * Getter method for the control with id='edmForm:alllearnersselect'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox getAlllearnersselect_1()  {
		return (com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox)findComponentInRoot("edmForm:alllearnersselect");
	}

	/**
	 * Getter method for the control with id='edmForm:resultswapbox2'
	 */
	public com.webmethods.caf.faces.component.select.SelectMany getResultswapbox2_1()  {
		return (com.webmethods.caf.faces.component.select.SelectMany)findComponentInRoot("edmForm:resultswapbox2");
	}

	/**
	 * Getter method for the control with id='edmForm:securityrolebp1'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlPanelGroup getSecurityrolebp1_1()  {
		return (com.webmethods.caf.faces.component.standard.HtmlPanelGroup)findComponentInRoot("edmForm:securityrolebp1");
	}

	/**
	 * Getter method for the control with id='edmForm:errorscript'
	 */
	public javax.faces.component.UIOutput getErrorscript_1()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("edmForm:errorscript");
	}

	
	/**
	 * Getter method for the control with id='edmForm:documenttypecodeselect'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getDocumenttypecodeselect()  {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne)findComponentInRoot("edmForm:documenttypecodeselect");
	}

	/**
	 * Getter method for the control with id='edmForm:fileChoose'
	 */
	public com.webmethods.caf.faces.component.input.FileInput getFileChoose_2()  {
		return (com.webmethods.caf.faces.component.input.FileInput)findComponentInRoot("edmForm:fileChoose");
	}

	/**
	 * Getter method for the control with id='edmForm:documenttypecodeselect'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getDocumenttypecodeselect_2()  {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne)findComponentInRoot("edmForm:documenttypecodeselect");
	}

	/**
	 * Getter method for the control with id='edmForm:associatecheckbox'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getAssociatecheckbox_2()  {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne)findComponentInRoot("edmForm:associatecheckbox");
	}

	/**
	 * Getter method for the control with id='edmForm:learnersearchtext1input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnersearchtext1input_2()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:learnersearchtext1input");
	}

	/**
	 * Getter method for the control with id='edmForm:learnersearchtext2input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnersearchtext2input_2()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:learnersearchtext2input");
	}

	/**
	 * Getter method for the control with id='edmForm:providersearchtext1input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getProvidersearchtext1input_2()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:providersearchtext1input");
	}

	/**
	 * Getter method for the control with id='edmForm:associatecheckbox'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getAssociatecheckbox()  {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne)findComponentInRoot("edmForm:associatecheckbox");
	}

	/**
	 * Getter method for the control with id='edmForm:associatecheckbox'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getAssociatecheckbox_3()  {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne)findComponentInRoot("edmForm:associatecheckbox");
	}

	/**
	 * Getter method for the control with id='edmForm:learnersearchtext1input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnersearchtext1input()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:learnersearchtext1input");
	}

	/**
	 * Getter method for the control with id='edmForm:learnersearchtext2input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnersearchtext2input()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:learnersearchtext2input");
	}

	/**
	 * Getter method for the control with id='edmForm:learnersearchtext1input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnersearchtext1input_3()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:learnersearchtext1input");
	}

	/**
	 * Getter method for the control with id='edmForm:learnersearchtext2input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnersearchtext2input_3()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:learnersearchtext2input");
	}

	/**
	 * Getter method for the control with id='edmForm:providersearchtext1input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getProvidersearchtext1input()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:providersearchtext1input");
	}

	/**
	 * Getter method for the control with id='edmForm:providersearchtext1input'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getProvidersearchtext1input_3()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("edmForm:providersearchtext1input");
	}

	/**
	 * Getter method for the control with id='edmForm:resultswapbox'
	 */
	public com.webmethods.caf.faces.component.select.SelectMany getResultswapbox()  {
		return (com.webmethods.caf.faces.component.select.SelectMany)findComponentInRoot("edmForm:resultswapbox");
	}

	/**
	 * Getter method for the control with id='edmForm:alllearnersselect'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox getAlllearnersselect()  {
		return (com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox)findComponentInRoot("edmForm:alllearnersselect");
	}

	/**
	 * Getter method for the control with id='edmForm:resultswapbox'
	 */
	public com.webmethods.caf.faces.component.select.SelectMany getResultswapbox_2()  {
		return (com.webmethods.caf.faces.component.select.SelectMany)findComponentInRoot("edmForm:resultswapbox");
	}

	/**
	 * Getter method for the control with id='edmForm:alllearnersselect'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox getAlllearnersselect_2()  {
		return (com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox)findComponentInRoot("edmForm:alllearnersselect");
	}

	/**
	 * Getter method for the control with id='edmForm:resultswapbox2'
	 */
	public com.webmethods.caf.faces.component.select.SelectMany getResultswapbox2()  {
		return (com.webmethods.caf.faces.component.select.SelectMany)findComponentInRoot("edmForm:resultswapbox2");
	}

	/**
	 * Getter method for the control with id='edmForm:resultswapbox2'
	 */
	public com.webmethods.caf.faces.component.select.SelectMany getResultswapbox2_2()  {
		return (com.webmethods.caf.faces.component.select.SelectMany)findComponentInRoot("edmForm:resultswapbox2");
	}

	/**
	 * Getter method for the control with id='edmForm:securityrolebp1'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlPanelGroup getSecurityrolebp1()  {
		return (com.webmethods.caf.faces.component.standard.HtmlPanelGroup)findComponentInRoot("edmForm:securityrolebp1");
	}

	/**
	 * Getter method for the control with id='edmForm:securityrolebp1'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlPanelGroup getSecurityrolebp1_2()  {
		return (com.webmethods.caf.faces.component.standard.HtmlPanelGroup)findComponentInRoot("edmForm:securityrolebp1");
	}

	/**
	 * Getter method for the control with id='edmForm:errorscript'
	 */
	public javax.faces.component.UIOutput getErrorscript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("edmForm:errorscript");
	}

	/**
	 * Getter method for the control with id='edmForm:errorscript'
	 */
	public javax.faces.component.UIOutput getErrorscript_2()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("edmForm:errorscript");
	}

	/**
	 * Getter method for the control with id='edmForm:resultswapbox'
	 */
	public com.webmethods.caf.faces.component.select.SelectMany getResultswapbox_3()  {
		return (com.webmethods.caf.faces.component.select.SelectMany)findComponentInRoot("edmForm:resultswapbox");
	}

	/**
	 * Getter method for the control with id='edmForm:alllearnersselect'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox getAlllearnersselect_3()  {
		return (com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox)findComponentInRoot("edmForm:alllearnersselect");
	}

	/**
	 * Getter method for the control with id='edmForm:resultswapbox'
	 */
	public com.webmethods.caf.faces.component.select.SelectMany getResultswapbox_4()  {
		return (com.webmethods.caf.faces.component.select.SelectMany)findComponentInRoot("edmForm:resultswapbox");
	}

	/**
	 * Getter method for the control with id='edmForm:alllearnersselect'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox getAlllearnersselect_4()  {
		return (com.webmethods.caf.faces.component.standard.HtmlSelectBooleanCheckbox)findComponentInRoot("edmForm:alllearnersselect");
	}

	/**
	 * File copy method using try with resources
	 * @param fileItem
	 * @param destination
	 */
	private void copyFile(FileItem fileItem, String destination) {
		Path path = Paths.get(destination);
		try (java.io.InputStream in = fileItem.getInputStream()) {
			java.nio.file.Files.copy(in, path, REPLACE_EXISTING);
		} catch (IOException e) {
			log("IOException in copying file " + e);
			e.printStackTrace();
		}
	}
	
	

	/**
	 * Asynchronously deletes all previous files from the case-worker folder if any exist. IT CR 141999
	 * 
	 */
	private static final ExecutorService DELETE_SERVICE = Executors.newSingleThreadExecutor();
	
	
	private transient com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getassociatelearnerseach_wsd.GetAssociateLearnerSearch getAssociateLearnerSearch = null;
	private java.lang.String associateSearchLearnerIdInput;
	private static final String[][] GETASSOCIATELEARNERSEARCH_PROPERTY_BINDINGS = new String[][] {
		{"#{getAssociateLearnerSearch.authCredentials.authenticationMethod}", "1"},
		{"#{getAssociateLearnerSearch.authCredentials.requiresAuth}", "true"},
		{"#{getAssociateLearnerSearch.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.EDM.WSD:getAssociateLearnerSeach_WSD"},
		{"#{getAssociateLearnerSearch.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAssociateLearnerSearch.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getAssociateLearnerSearch.parameters.fs_getassociatelearnersearch.learner_id}", "#{EdmDefaultviewView.associateSearchLearnerIdInput}"},
	};
	private java.lang.Boolean displayAssociateConfirm;
	private transient com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getenquiriesbylearnerid.GetEnquiriesByLearnerId getEnquiriesByLearnerId = null;
	private static final String[][] GETENQUIRIESBYLEARNERID_PROPERTY_BINDINGS = new String[][] {
		{"#{getEnquiriesByLearnerId.authCredentials.authenticationMethod}", "1"},
		{"#{getEnquiriesByLearnerId.authCredentials.requiresAuth}", "true"},
		{"#{getEnquiriesByLearnerId.parameters.fs_getenquiriesbylearnerid.learnerId}", "#{EdmDefaultviewView.edm.reference_id}"},
		{"#{getEnquiriesByLearnerId.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.StudentEnquiry.WSD:WSD_getEnquiriesByLearnerId"},
		{"#{getEnquiriesByLearnerId.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getEnquiriesByLearnerId.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider enquiryProvider = null;
	private static final String[][] ENQUIRYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{enquiryProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getenquiriesbylearnerid.StudentEnquiry"},
		{"#{enquiryProvider.rowVariable}", "result"},
		{"#{enquiryProvider.array}", "#{EdmDefaultviewView.getEnquiriesByLearnerId.result}"},
		{"#{enquiryProvider.rowIdBinding}", "#{result.enquiryId}"},
	};
	private java.lang.String selectedEnquiryId;
	private java.lang.String selectedEnquiryText;
	private transient com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_setenquiryviewed.Fs_setenquiryviewed1 fs_setenquiryviewed = null;
	private static final String[][] FS_SETENQUIRYVIEWED_PROPERTY_BINDINGS = new String[][] {
		{"#{fs_setenquiryviewed.authCredentials.authenticationMethod}", "1"},
		{"#{fs_setenquiryviewed.authCredentials.requiresAuth}", "true"},
		{"#{fs_setenquiryviewed.parameters.fs_setenquiryviewed.userId}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{fs_setenquiryviewed.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{fs_setenquiryviewed.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{fs_setenquiryviewed.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.StudentEnquiry.WSD:WSD_setEnquiryViewed"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getddenquiryoptions.GetDDEnquiryOptions getDDEnquiryOptions = null;
	private static final String[][] GETDDENQUIRYOPTIONS_PROPERTY_BINDINGS = new String[][] {
		{"#{getDDEnquiryOptions.authCredentials.authenticationMethod}", "1"},
		{"#{getDDEnquiryOptions.authCredentials.requiresAuth}", "true"},
		{"#{getDDEnquiryOptions.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDDEnquiryOptions.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDDEnquiryOptions.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.StudentEnquiry.WSD:WSD_getDDEnquiryOptions"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider enquiryOptionDDProvider = null;
	private java.lang.String selectedEnquiryType;
	private java.lang.String selectedEnquirySession;
	private static final String[][] EDITENQUIRYLINK_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getddenquirysession.GetDDEnquirySession getDDEnquirySession = null;
	private static final String[][] GETDDENQUIRYSESSION_PROPERTY_BINDINGS = new String[][] {
		{"#{getDDEnquirySession.authCredentials.authenticationMethod}", "1"},
		{"#{getDDEnquirySession.authCredentials.requiresAuth}", "true"},
		{"#{getDDEnquirySession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.StudentEnquiry.WSD:WSD_getDDEnquirySession"},
		{"#{getDDEnquirySession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDDEnquirySession.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_updatestudentenquiry.UpdateStudentEnquiry updateStudentEnquiry = null;
	private static final String[][] APPLYEDITSTUDENTENQUIRY_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String sessionCodeEditValue;
	private java.lang.Boolean isEnquiryViewed = false;
	private static final String[][] ENQUIRYOPTIONDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{enquiryOptionDDProvider.rowVariable}", "result"},
		{"#{enquiryOptionDDProvider.valueBinding}", "#{result.value}"},
		{"#{enquiryOptionDDProvider.labelBinding}", "#{result.label}"},
		{"#{enquiryOptionDDProvider.array}", "#{EdmDefaultviewView.getDDEnquiryOptions.result}"},
		{"#{enquiryOptionDDProvider.noSelectionOption}", "true"},
	};
	private static final String[][] UPDATESTUDENTENQUIRY_PROPERTY_BINDINGS = new String[][] {
		{"#{updateStudentEnquiry.authCredentials.authenticationMethod}", "1"},
		{"#{updateStudentEnquiry.authCredentials.requiresAuth}", "true"},
		{"#{updateStudentEnquiry.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.StudentEnquiry.WSD:WSD_updateStudentEnquiry"},
		{"#{updateStudentEnquiry.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateStudentEnquiry.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateStudentEnquiry.parameters.fs_updatestudentenquiry.enquiryId}", "#{EdmDefaultviewView.selectedEnquiryId}"},
		{"#{updateStudentEnquiry.parameters.fs_updatestudentenquiry.userId}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updateStudentEnquiry.parameters.fs_updatestudentenquiry.enquiryOption}", "#{EdmDefaultviewView.selectedEnquiryType}"},
		{"#{updateStudentEnquiry.parameters.fs_updatestudentenquiry.sessionCode}", "#{EdmDefaultviewView.selectedEnquirySession}"},
	};
	public void deletePreviousFiles(final String filename) {
		String user = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		final File folder = new File(getGetEDMConfigData().getResult().getEdmConfigDataDoc().getEdm_server_path() + user.toLowerCase());
		// Asynchronous deletion of files
		DELETE_SERVICE.submit(new Runnable() {
			public void run() {
				if (folder.isDirectory()) {
					for (File f : folder.listFiles()) {
						// Empty folders get deleted so check if file
						if (f.isFile()) {
							// Don't delete file we are working with
							if (!f.getName().equalsIgnoreCase(filename)) {
								f.delete();
							}
						}
					}
				}
			}
		});

	}

	public String associateSearchLearnerId() {
		log(this.getAssociateSearchLearnerIdInput());
		

		this.getGetAssociateLearnerSearch().refresh();
		this.setDisplayAssociateConfirm(true);
		
		if(this.getAssociateSearchLearnerIdInput()==null||this.getAssociateSearchLearnerIdInput()==""){
			log("Learner ID was null, associate failed");
			//if this is set to false, it displays the "Learner not found" notification.
			this.setDisplayAssociateConfirm(false);
		}else {
			log("----------------------------getGet(); " +  this.getGetAssociateLearnerSearch().getResult().getForename());
			
			//checks to make sure that the service has returned values, otherwise it does not show the confirmation
			if(this.getGetAssociateLearnerSearch().getResult().getForename()==""||this.getGetAssociateLearnerSearch().getResult().getForename()==null) {
			log("Learner does not exist, associate failed");
			this.setDisplayAssociateConfirm(false);
			}
		}	
		
		return null;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getassociatelearnerseach_wsd.GetAssociateLearnerSearch getGetAssociateLearnerSearch()  {
		if (getAssociateLearnerSearch == null) {
		    getAssociateLearnerSearch = (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getassociatelearnerseach_wsd.GetAssociateLearnerSearch)resolveExpression("#{getAssociateLearnerSearch}");
		}
	
	    resolveDataBinding(GETASSOCIATELEARNERSEARCH_PROPERTY_BINDINGS, getAssociateLearnerSearch, "getAssociateLearnerSearch", false, false);
		return getAssociateLearnerSearch;
	}

	public java.lang.String getAssociateSearchLearnerIdInput()  {
		
		return associateSearchLearnerIdInput;
	}

	public void setAssociateSearchLearnerIdInput(java.lang.String associateSearchLearnerIdInput)  {
		this.associateSearchLearnerIdInput = associateSearchLearnerIdInput;
	}

	public java.lang.Boolean getDisplayAssociateConfirm()  {
		
		return displayAssociateConfirm;
	}

	public void setDisplayAssociateConfirm(java.lang.Boolean displayAssociateConfirm)  {
		this.displayAssociateConfirm = displayAssociateConfirm;
	}
	
	
	//STUDENT ENQUIRIES CODE//

	public com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getenquiriesbylearnerid.GetEnquiriesByLearnerId getGetEnquiriesByLearnerId()  {
		if (getEnquiriesByLearnerId == null) {
		    getEnquiriesByLearnerId = (com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getenquiriesbylearnerid.GetEnquiriesByLearnerId)resolveExpression("#{getEnquiriesByLearnerId}");
		}
	
	    resolveDataBinding(GETENQUIRIESBYLEARNERID_PROPERTY_BINDINGS, getEnquiriesByLearnerId, "getEnquiriesByLearnerId", false, false);
		return getEnquiriesByLearnerId;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getEnquiryProvider()  {
		if (enquiryProvider == null) {
		    enquiryProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{EnquiryProvider}");
		}
	
	    resolveDataBinding(ENQUIRYPROVIDER_PROPERTY_BINDINGS, enquiryProvider, "enquiryProvider", false, false);
		return enquiryProvider;
	}

	public java.lang.String getSelectedEnquiryId()  {
		
		return selectedEnquiryId;
	}

	public java.lang.String getSelectedEnquiryText()  {
		
		return selectedEnquiryText;
	}

	public String viewEnquiryLink() {
		this.isEnquiryViewed = true;
		
		setSelectedEnquiryText();
		setSelectedEnquiryId();
		
		this.getFs_setenquiryviewed().getParameters().getFs_setenquiryviewed().setEnquiryId(selectedEnquiryId);
		this.getFs_setenquiryviewed().refresh();
		
		return null;
	}

	private void setSelectedEnquiryText() {
		String paramSelectedEnquiryText = PortalServlet.getCurrentRequest().getParameter("enquiryText");
		selectedEnquiryText = paramSelectedEnquiryText;
	}
	
	private void setSelectedEnquiryId() {
		String paramSelectedEnquiryId = PortalServlet.getCurrentRequest().getParameter("enquiryId");
		selectedEnquiryId = paramSelectedEnquiryId;
	}
	
	private void setSelectedEnquiryType() {
		String paramSelectedEnquiryType = PortalServlet.getCurrentRequest().getParameter("enquiryType");
		this.setSelectedEnquiryType(paramSelectedEnquiryType);
	}
	
	private void setSelectedEnquirySession() {
		String paramSelectedSessionCode = PortalServlet.getCurrentRequest().getParameter("enquirySession");
		selectedEnquirySession = paramSelectedSessionCode;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_setenquiryviewed.Fs_setenquiryviewed1 getFs_setenquiryviewed()  {
		if (fs_setenquiryviewed == null) {
		    fs_setenquiryviewed = (com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_setenquiryviewed.Fs_setenquiryviewed1)resolveExpression("#{Fs_setenquiryviewed}");
		}
	
	    resolveDataBinding(FS_SETENQUIRYVIEWED_PROPERTY_BINDINGS, fs_setenquiryviewed, "fs_setenquiryviewed", false, false);
		return fs_setenquiryviewed;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getddenquiryoptions.GetDDEnquiryOptions getGetDDEnquiryOptions()  {
		if (getDDEnquiryOptions == null) {
		    getDDEnquiryOptions = (com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getddenquiryoptions.GetDDEnquiryOptions)resolveExpression("#{getDDEnquiryOptions}");
		}
	
	    resolveDataBinding(GETDDENQUIRYOPTIONS_PROPERTY_BINDINGS, getDDEnquiryOptions, "getDDEnquiryOptions", false, false);
		return getDDEnquiryOptions;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getEnquiryOptionDDProvider()  {
		if (enquiryOptionDDProvider == null) {
		    enquiryOptionDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{EnquiryOptionDDProvider}");
		}
	
	    resolveDataBinding(ENQUIRYOPTIONDDPROVIDER_PROPERTY_BINDINGS, enquiryOptionDDProvider, "enquiryOptionDDProvider", false, false);
		return enquiryOptionDDProvider;
	}

	public java.lang.String getSelectedEnquiryType()  {
		
		return selectedEnquiryType;
	}
	
	public void setSelectedEnquiryType(java.lang.String SelectedEnquiryType)  {
		this.selectedEnquiryType = SelectedEnquiryType;
	}

	public java.lang.String getSelectedEnquirySession()  {
		
		return selectedEnquirySession;
	}
	
	public void setSelectedEnquirySession(java.lang.String SelectedEnquirySession)  {
		this.selectedEnquirySession = SelectedEnquirySession;
	}

	public String editEnquiryLink() {
		
	    setSelectedEnquiryId();
	    setSelectedEnquiryType();
	    setSelectedEnquirySession();
	    
		return null;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getddenquirysession.GetDDEnquirySession getGetDDEnquirySession()  {
		if (getDDEnquirySession == null) {
		    getDDEnquirySession = (com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_getddenquirysession.GetDDEnquirySession)resolveExpression("#{getDDEnquirySession}");
		}
	
	    resolveDataBinding(GETDDENQUIRYSESSION_PROPERTY_BINDINGS, getDDEnquirySession, "getDDEnquirySession", false, false);
		return getDDEnquirySession;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_updatestudentenquiry.UpdateStudentEnquiry getUpdateStudentEnquiry()  {
		if (updateStudentEnquiry == null) {
		    updateStudentEnquiry = (com.webmethods.caf.is.wsclient.steps_pt_ui.studentenquiry.wsd.wsd_updatestudentenquiry.UpdateStudentEnquiry)resolveExpression("#{updateStudentEnquiry}");
		}
	
	    resolveDataBinding(UPDATESTUDENTENQUIRY_PROPERTY_BINDINGS, updateStudentEnquiry, "updateStudentEnquiry", false, false);
		return updateStudentEnquiry;
	}

	public String applyEditStudentEnquiry() {
		
		this.getUpdateStudentEnquiry().refresh();
		this.getGetEnquiriesByLearnerId().refresh();
		
	    resolveDataBinding(APPLYEDITSTUDENTENQUIRY_PROPERTY_BINDINGS, this, "applyEditStudentEnquiry.this", true, false);
		return null;
	}

	public java.lang.String getSessionCodeEditValue()  {
		
		return sessionCodeEditValue;
	}

	public void setSessionCodeEditValue(java.lang.String sessionCodeEditValue)  {
		this.sessionCodeEditValue = sessionCodeEditValue;
	}

	public java.lang.Boolean getIsEnquiryViewed()  {
		
		return isEnquiryViewed;
	}

	public void setIsEnquiryViewed(java.lang.Boolean isEnquiryViewed)  {
		this.isEnquiryViewed = isEnquiryViewed;
	}
	
	

}