// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements zmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(int i, long j, zmc zmcVar, TLRPC.WallPaper wallPaper) {
        this.d = zmcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zmc
    public final void a(Object obj) {
        String str;
        TLRPC.Chat chat;
        byte b = this.a;
        int i = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                bac bacVar = (bac) obj3;
                om3 om3Var = (om3) obj2;
                Boolean bool = (Boolean) obj;
                if (bacVar != null) {
                    bacVar.finishFragment();
                    om3Var.removeSelfFromStack();
                } else {
                    om3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j));
                        str = tlc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    m41 b0 = m41.b0(S);
                    SpannableStringBuilder V2 = bm.V2(ii6.a0(null, null, bool.booleanValue() ? 2131752963 : 2131752962, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), V2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                zmc zmcVar = (zmc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                z5d z5dVar = (z5d) obj;
                if (z5dVar == null) {
                    tt5 b2 = tt5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = bm.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / bm.p) + "_" + (Math.max(point.x, point.y) / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new fg((Object) zmcVar, this.b, this.c, (byte) 3);
                    st5.z().J(imageReceiver, null);
                    break;
                } else {
                    zmcVar.a(z5dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    e18.g(j);
                    e18.d.remove(e18.a(i, j));
                    e18.c();
                    e18.s(2131749499, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    e41 G = e18.h().G(R.raw.contact_check, 3, ii6.a0(null, null, 2131749539, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ zu0(bac bacVar, om3 om3Var, long j, int i) {
        this.d = bacVar;
        this.e = om3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ zu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
