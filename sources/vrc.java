// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vrc implements ed, efc, ffc {
    public final /* synthetic */ otc a;

    public /* synthetic */ vrc(otc otcVar) {
        this.a = otcVar;
    }

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.a0(tacVar, view));
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.Z((tac) obj, (View) obj2);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        otc otcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            otcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
