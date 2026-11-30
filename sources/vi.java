// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vi extends ecc {
    public final /* synthetic */ byte e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi(Object obj, byte b) {
        super("@stickers", (pqb) null);
        this.e = b;
        this.f = obj;
    }

    @Override // ecc, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                break;
            case 1:
                pf5 pf5Var = ((nf5) this.f).d;
                i = ((e) pf5Var).currentAccount;
                ef7.s1(i).H3("stickers", pf5Var, 1, null);
                break;
            case 2:
                ((r38) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                break;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                i2 = ((e) stickersActivity).currentAccount;
                ef7.s1(i2).H3("stickers", stickersActivity, 3, null);
                break;
            case 4:
                p8b p8bVar = (p8b) this.f;
                ef7.s1(p8bVar.a).H3(getURL(), p8bVar.F1, 1, null);
                p8bVar.dismiss();
                break;
            default:
                hl.g(getURL());
                e31.b0((o41) this.f).k(false).j();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi(Object obj, String str, byte b) {
        super(str, (pqb) null);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi(String str, pqb pqbVar) {
        super(str, pqbVar);
        this.e = (byte) 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(String str, e eVar) {
        super(str, (pqb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
