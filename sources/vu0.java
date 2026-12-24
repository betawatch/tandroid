// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu0 implements cqc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vu0(int i, long j, cqc cqcVar, TLRPC.WallPaper wallPaper) {
        this.d = cqcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cqc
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
                scc sccVar = (scc) obj3;
                om3 om3Var = (om3) obj2;
                Boolean bool = (Boolean) obj;
                if (sccVar != null) {
                    sccVar.finishFragment();
                    om3Var.removeSelfFromStack();
                } else {
                    om3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
                        str = moc.l(Z1);
                        chat = Z1;
                    } else {
                        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    j41 b0 = j41.b0(T);
                    SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, bool.booleanValue() ? 2131752963 : 2131752962, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), W2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                cqc cqcVar = (cqc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                i9d i9dVar = (i9d) obj;
                if (i9dVar == null) {
                    gu5 b2 = gu5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.z1 = false;
                    Point point = bm.q;
                    imageReceiver.b0(b2, (Math.min(point.x, point.y) / bm.p) + "_" + (Math.max(point.x, point.y) / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new fg((Object) cqcVar, this.b, this.c, (byte) 3);
                    fu5.z().J(imageReceiver, null);
                    break;
                } else {
                    cqcVar.a(i9dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    t28.g(j);
                    t28.d.remove(t28.a(i, j));
                    t28.c();
                    t28.s(2131749462, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    b41 G = t28.h().G(R.raw.contact_check, 3, wi6.a0(null, null, 2131749502, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ vu0(scc sccVar, om3 om3Var, long j, int i) {
        this.d = sccVar;
        this.e = om3Var;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ vu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
