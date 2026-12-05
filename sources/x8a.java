// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x8a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ b8 b;
    public final /* synthetic */ b8 c;
    public final /* synthetic */ b8 d;
    public final /* synthetic */ b8 e;
    public final /* synthetic */ b8 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ b8 n;
    public final /* synthetic */ b8 r;
    public final /* synthetic */ Object s;

    public /* synthetic */ x8a(b8 b8Var, f4b f4bVar, b8 b8Var2, b8 b8Var3, b8 b8Var4, b8 b8Var5, boolean z, b8 b8Var6, b8 b8Var7) {
        this.b = b8Var;
        this.s = f4bVar;
        this.c = b8Var2;
        this.d = b8Var3;
        this.e = b8Var4;
        this.f = b8Var5;
        this.h = z;
        this.n = b8Var6;
        this.r = b8Var7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b8 b8Var = this.r;
        b8 b8Var2 = this.n;
        boolean z = this.h;
        b8 b8Var3 = this.f;
        b8 b8Var4 = this.e;
        b8 b8Var5 = this.d;
        b8 b8Var6 = this.c;
        Object obj = this.s;
        b8 b8Var7 = this.b;
        switch (b) {
            case 0:
                f4b f4bVar = ((y8a) obj).c.P1;
                b8Var7.j(ag6.M0(f4bVar.e ? 2131750148 : 2131750149, null), f4bVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                b8Var6.setChecked(TLObject.hasFlag(f4bVar.g, 1));
                b8Var5.setChecked(TLObject.hasFlag(f4bVar.g, 2));
                b8Var4.setChecked(TLObject.hasFlag(f4bVar.g, 4));
                b8Var3.setChecked(TLObject.hasFlag(f4bVar.g, 8));
                if (z) {
                    b8Var2.setChecked(TLObject.hasFlag(f4bVar.g, 256));
                    b8Var.setChecked(TLObject.hasFlag(f4bVar.g, 512));
                    break;
                }
                break;
            default:
                f4b f4bVar2 = (f4b) obj;
                if (b8Var7 != null) {
                    b8Var7.j(ag6.M0(f4bVar2.e ? 2131750148 : 2131750149, null), f4bVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                b8Var6.setChecked(TLObject.hasFlag(f4bVar2.g, 1));
                b8Var5.setChecked(TLObject.hasFlag(f4bVar2.g, 2));
                b8Var4.setChecked(TLObject.hasFlag(f4bVar2.g, 4));
                b8Var3.setChecked(TLObject.hasFlag(f4bVar2.g, 8));
                if (z) {
                    b8Var2.setChecked(TLObject.hasFlag(f4bVar2.g, 256));
                    b8Var.setChecked(TLObject.hasFlag(f4bVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x8a(y8a y8aVar, b8 b8Var, b8 b8Var2, b8 b8Var3, b8 b8Var4, b8 b8Var5, boolean z, b8 b8Var6, b8 b8Var7) {
        this.s = y8aVar;
        this.b = b8Var;
        this.c = b8Var2;
        this.d = b8Var3;
        this.e = b8Var4;
        this.f = b8Var5;
        this.h = z;
        this.n = b8Var6;
        this.r = b8Var7;
    }
}
