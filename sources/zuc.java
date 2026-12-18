// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zuc extends msc {
    public final yuc e;

    public zuc(yuc yucVar) {
        this.e = yucVar;
    }

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.i(new bt1((byte) 17));
        return this.fragmentView;
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        bvc.d(this.e, arrayList);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // msc
    public final CharSequence h0() {
        return on6.M0(2131750466, null);
    }

    @Override // msc
    public final void i0(zqc zqcVar, View view) {
        bvc.b(this.e, zqcVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // msc
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
