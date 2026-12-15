// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements cnc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(int i, long j, cnc cncVar, TLRPC.WallPaper wallPaper) {
        this.d = cncVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cnc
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
                dac dacVar = (dac) obj3;
                om3 om3Var = (om3) obj2;
                Boolean bool = (Boolean) obj;
                if (dacVar != null) {
                    dacVar.finishFragment();
                    om3Var.removeSelfFromStack();
                } else {
                    om3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j));
                        str = wlc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    m41 b0 = m41.b0(S);
                    SpannableStringBuilder V2 = bm.V2(ki6.a0(null, null, bool.booleanValue() ? 2131752963 : 2131752962, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), V2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                cnc cncVar = (cnc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                b6d b6dVar = (b6d) obj;
                if (b6dVar == null) {
                    vt5 b2 = vt5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = bm.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / bm.p) + "_" + (Math.max(point.x, point.y) / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new fg((Object) cncVar, this.b, this.c, (byte) 3);
                    ut5.z().J(imageReceiver, null);
                    break;
                } else {
                    cncVar.a(b6dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    g18.g(j);
                    g18.d.remove(g18.a(i, j));
                    g18.c();
                    g18.s(2131749499, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    e41 G = g18.h().G(R.raw.contact_check, 3, ki6.a0(null, null, 2131749539, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ zu0(dac dacVar, om3 om3Var, long j, int i) {
        this.d = dacVar;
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
