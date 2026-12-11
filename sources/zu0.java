// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements xkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(int i, long j, xkc xkcVar, TLRPC.WallPaper wallPaper) {
        this.d = xkcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xkc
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
                z7c z7cVar = (z7c) obj3;
                am3 am3Var = (am3) obj2;
                Boolean bool = (Boolean) obj;
                if (z7cVar != null) {
                    z7cVar.finishFragment();
                    am3Var.removeSelfFromStack();
                } else {
                    am3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
                        str = rjc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    m41 b0 = m41.b0(S);
                    SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, bool.booleanValue() ? 2131752963 : 2131752962, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), V2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                xkc xkcVar = (xkc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                u3d u3dVar = (u3d) obj;
                if (u3dVar == null) {
                    vs5 b2 = vs5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = am.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / am.p) + "_" + (Math.max(point.x, point.y) / am.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new eg((Object) xkcVar, this.b, this.c, (byte) 3);
                    us5.z().J(imageReceiver, null);
                    break;
                } else {
                    xkcVar.a(u3dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    b08.g(j);
                    b08.d.remove(b08.a(i, j));
                    b08.c();
                    b08.s(2131749508, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    e41 G = b08.h().G(R.raw.contact_check, 3, jh6.a0(null, null, 2131749548, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ zu0(z7c z7cVar, am3 am3Var, long j, int i) {
        this.d = z7cVar;
        this.e = am3Var;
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
