// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements xmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(int i, long j, xmc xmcVar, TLRPC.WallPaper wallPaper) {
        this.d = xmcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xmc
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
                z9c z9cVar = (z9c) obj3;
                om3 om3Var = (om3) obj2;
                Boolean bool = (Boolean) obj;
                if (z9cVar != null) {
                    z9cVar.finishFragment();
                    om3Var.removeSelfFromStack();
                } else {
                    om3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j));
                        str = rlc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    m41 b0 = m41.b0(S);
                    SpannableStringBuilder V2 = bm.V2(hi6.a0(null, null, bool.booleanValue() ? 2131752963 : 2131752962, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), V2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                xmc xmcVar = (xmc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                x5d x5dVar = (x5d) obj;
                if (x5dVar == null) {
                    st5 b2 = st5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = bm.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / bm.p) + "_" + (Math.max(point.x, point.y) / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new fg((Object) xmcVar, this.b, this.c, (byte) 3);
                    rt5.z().J(imageReceiver, null);
                    break;
                } else {
                    xmcVar.a(x5dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    d18.g(j);
                    d18.d.remove(d18.a(i, j));
                    d18.c();
                    d18.s(2131749499, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    e41 G = d18.h().G(R.raw.contact_check, 3, hi6.a0(null, null, 2131749539, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ zu0(z9c z9cVar, om3 om3Var, long j, int i) {
        this.d = z9cVar;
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
