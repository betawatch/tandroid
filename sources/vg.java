// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;

    public /* synthetic */ vg(byte b, String str, e eVar) {
        this.a = b;
        this.b = str;
        this.c = eVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        e eVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
                    intent.putExtra("sms_body", j03.r(eVar.getCurrentAccount()).s(1));
                    eVar.getParentActivity().startActivityForResult(intent, 500);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                try {
                    eVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str)), 500);
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
        }
    }
}
