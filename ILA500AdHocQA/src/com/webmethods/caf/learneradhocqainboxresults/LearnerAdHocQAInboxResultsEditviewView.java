/**
 * 
 */
package com.webmethods.caf.learneradhocqainboxresults;

/**
 * @author Neil
 *
 */
public class LearnerAdHocQAInboxResultsEditviewView extends com.webmethods.caf.faces.bean.search.BaseSearchResultOptionsPageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.learneradhocqainboxresults.LearnerAdHocQAInboxResults learnerAdHocQAInboxResults = null;

	/**
	 * @return
	 */
	protected String getSearchResultControlId() {
		return "searchResultsTableControl";
	}

	public com.webmethods.caf.learneradhocqainboxresults.LearnerAdHocQAInboxResults getLearnerAdHocQAInboxResults()  {
		if (learnerAdHocQAInboxResults == null) {
		    learnerAdHocQAInboxResults = (com.webmethods.caf.learneradhocqainboxresults.LearnerAdHocQAInboxResults)resolveExpression("#{LearnerAdHocQAInboxResults}");
		}
		return learnerAdHocQAInboxResults;
	}

}