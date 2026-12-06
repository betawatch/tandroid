// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zc implements AdapterView.OnItemClickListener {
    public final /* synthetic */ dd a;
    public final /* synthetic */ ad b;

    public zc(ad adVar, dd ddVar) {
        this.b = adVar;
        this.a = ddVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ad adVar = this.b;
        DialogInterface.OnClickListener onClickListener = adVar.j;
        dd ddVar = this.a;
        onClickListener.onClick(ddVar.b, i);
        if (adVar.l) {
            return;
        }
        ddVar.b.dismiss();
    }
}
