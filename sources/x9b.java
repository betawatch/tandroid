// default package

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x9b implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ c98[] c;
    public final /* synthetic */ TL_stars.TL_starGiftUnique d;

    public /* synthetic */ x9b(hdb hdbVar, c98[] c98VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = c98VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        c98[] c98VarArr = this.c;
        hdb hdbVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                c98VarArr[0].dismiss();
                Context context = hdbVar.getContext();
                int i = hdbVar.a;
                long longValue = l.longValue();
                bqd bqdVar = hdbVar.K0;
                y71 y71Var = hdbVar.e2;
                Objects.requireNonNull(y71Var);
                sh7 sh7Var = new sh7(y71Var, (byte) 8);
                w51 j = hdbVar.j();
                n9b n9bVar = new n9b(hdbVar, (byte) 11);
                HashMap hashMap = w88.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    wdd wddVar = new wdd();
                    wddVar.slug = tL_starGiftUnique.slug;
                    wddVar.amount = longValue;
                    String j2 = w88.j(tL_starGiftUnique);
                    w88.s(context, i, wddVar, tL_starGiftUnique.onchain_sale ? Boolean.valueOf(tL_starGiftUnique.fixed_sale) : null, bqdVar, sh7Var, j, new l88(longValue, tL_starGiftUnique, context, i, bqdVar, j2, n9bVar), null);
                    break;
                }
                break;
            default:
                c98VarArr[0].dismiss();
                Context context2 = hdbVar.getContext();
                int i2 = hdbVar.a;
                long longValue2 = l.longValue();
                bqd bqdVar2 = hdbVar.K0;
                y71 y71Var2 = hdbVar.e2;
                Objects.requireNonNull(y71Var2);
                sh7 sh7Var2 = new sh7(y71Var2, (byte) 8);
                w51 j3 = hdbVar.j();
                n9b n9bVar2 = new n9b(hdbVar, (byte) 9);
                HashMap hashMap2 = w88.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    wdd wddVar2 = new wdd();
                    wddVar2.slug = tL_starGiftUnique2.slug;
                    wddVar2.amount = longValue2;
                    w88.s(context2, i2, wddVar2, Boolean.TRUE, bqdVar2, sh7Var2, j3, new l88(tL_starGiftUnique2, longValue2, context2, i2, bqdVar2, w88.j(tL_starGiftUnique2), n9bVar2), null);
                    break;
                }
                break;
        }
    }
}
