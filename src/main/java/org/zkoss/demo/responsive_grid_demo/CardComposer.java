package org.zkoss.demo.responsive_grid_demo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.util.Clients;

public class CardComposer extends SelectorComposer<Component> {

	@Override
	public void doAfterCompose(Component comp) throws Exception {
		super.doAfterCompose(comp);
		for (Iterator<List<String>> iterator = ModelData.getModelData().iterator(); iterator.hasNext();) {
			List<String> content = iterator.next();
			Map args = new HashMap();
			args.put("modelData", content);
			Executions.createComponents("cardTemplate.zul", comp, args );
		}
	}
}
