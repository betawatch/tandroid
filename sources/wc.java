// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wc implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ad a;
    public final /* synthetic */ xc b;

    public wc(xc xcVar, ad adVar) {
        this.b = xcVar;
        this.a = adVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        xc xcVar = this.b;
        DialogInterface.OnClickListener onClickListener = xcVar.j;
        ad adVar = this.a;
        onClickListener.onClick(adVar.b, i);
        if (xcVar.l) {
            return;
        }
        adVar.b.dismiss();
    }
}
