// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zab implements fyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ zab(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // fyc
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.x2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                meb mebVar = this.b;
                gx0 gx0Var = new gx0((Object) mebVar, obj3, (Object) arrayList, obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                    if ((starGift instanceof TL_stars.TL_starGiftUnique) && !mebVar.V2.contains(starGift.slug) && (mebVar.W2.contains(starGift.slug) || mebVar.B2((TL_stars.TL_starGiftUnique) starGift) || (!TextUtils.isEmpty(starGift.gift_address) && c.F(mebVar.a).D().c(starGift.gift_address)))) {
                        arrayList2.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    mebVar.g2(arrayList2, 0, new n18((Object) new boolean[]{false}, (Object) gx0Var, (Object) new int[]{arrayList2.size()}, (byte) 10));
                    break;
                } else {
                    gx0Var.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }
}
