// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xwc implements nd, dkc, ekc {
    public final /* synthetic */ pyc a;

    public /* synthetic */ xwc(pyc pycVar) {
        this.a = pycVar;
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(rfcVar, view));
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((rfc) obj, (View) obj2);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        pyc pycVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            pycVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
