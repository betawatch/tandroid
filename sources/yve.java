// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yve implements ve, ohe, phe {
    public final /* synthetic */ pxe a;

    public /* synthetic */ yve(pxe pxeVar) {
        this.a = pxeVar;
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(lceVar, view));
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((lce) obj, (View) obj2);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        pxe pxeVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            pxeVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
