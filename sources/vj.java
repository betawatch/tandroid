// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vj extends ibc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj(Object obj, byte b) {
        super("@stickers", (spb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // ibc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                gf5 gf5Var = ((ef5) this.f).d;
                i = ((e) gf5Var).currentAccount;
                ye7.t1(i).I3("stickers", gf5Var, 1, null);
                break;
            case 2:
                ((u28) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                ye7.t1(i2).I3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                p7b p7bVar = (p7b) this.f;
                ye7.t1(p7bVar.a).I3(getURL(), p7bVar.F1, 1, null);
                p7bVar.dismiss();
                break;
            default:
                hm.g(getURL());
                d41.b0((n51) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj(byte b, Object obj, String str) {
        super(str, (spb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj(String str, spb spbVar) {
        super(str, spbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(String str, e eVar) {
        super(str, (spb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
