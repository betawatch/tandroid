// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wab implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ aa8[] c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;

    public /* synthetic */ wab(geb gebVar, aa8[] aa8VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = aa8VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        aa8[] aa8VarArr = this.c;
        geb gebVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                aa8VarArr[0].dismiss();
                Context context = gebVar.getContext();
                int i = gebVar.a;
                long longValue = l.longValue();
                krd krdVar = gebVar.K0;
                z71 z71Var = gebVar.e2;
                Objects.requireNonNull(z71Var);
                gi7 gi7Var = new gi7(z71Var, (byte) 8);
                x51 j = gebVar.j();
                mab mabVar = new mab(gebVar, (byte) 11);
                HashMap hashMap = u98.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    gfd gfdVar = new gfd();
                    gfdVar.slug = tL_starGiftUnique.slug;
                    gfdVar.amount = longValue;
                    String j2 = u98.j(tL_starGiftUnique);
                    u98.s(context, i, gfdVar, tL_starGiftUnique.onchain_sale ? Boolean.valueOf(tL_starGiftUnique.fixed_sale) : null, krdVar, gi7Var, j, new i98(longValue, tL_starGiftUnique, context, i, krdVar, j2, mabVar), null);
                    break;
                }
                break;
            default:
                aa8VarArr[0].dismiss();
                Context context2 = gebVar.getContext();
                int i2 = gebVar.a;
                long longValue2 = l.longValue();
                krd krdVar2 = gebVar.K0;
                z71 z71Var2 = gebVar.e2;
                Objects.requireNonNull(z71Var2);
                gi7 gi7Var2 = new gi7(z71Var2, (byte) 8);
                x51 j3 = gebVar.j();
                mab mabVar2 = new mab(gebVar, (byte) 9);
                HashMap hashMap2 = u98.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    gfd gfdVar2 = new gfd();
                    gfdVar2.slug = tL_starGiftUnique2.slug;
                    gfdVar2.amount = longValue2;
                    u98.s(context2, i2, gfdVar2, Boolean.TRUE, krdVar2, gi7Var2, j3, new i98(tL_starGiftUnique2, longValue2, context2, i2, krdVar2, u98.j(tL_starGiftUnique2), mabVar2), null);
                    break;
                }
                break;
        }
    }
}
