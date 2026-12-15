// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements qmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(int i, long j, qmc qmcVar, TLRPC.WallPaper wallPaper) {
        this.d = qmcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qmc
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
                s9c s9cVar = (s9c) obj3;
                nm3 nm3Var = (nm3) obj2;
                Boolean bool = (Boolean) obj;
                if (s9cVar != null) {
                    s9cVar.finishFragment();
                    nm3Var.removeSelfFromStack();
                } else {
                    nm3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j));
                        str = klc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    m41 b0 = m41.b0(S);
                    SpannableStringBuilder V2 = bm.V2(fi6.a0(null, null, bool.booleanValue() ? 2131752963 : 2131752962, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), V2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                qmc qmcVar = (qmc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                n5d n5dVar = (n5d) obj;
                if (n5dVar == null) {
                    qt5 b2 = qt5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = bm.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / bm.p) + "_" + (Math.max(point.x, point.y) / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new fg((Object) qmcVar, this.b, this.c, (byte) 3);
                    pt5.z().J(imageReceiver, null);
                    break;
                } else {
                    qmcVar.a(n5dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    a18.g(j);
                    a18.d.remove(a18.a(i, j));
                    a18.c();
                    a18.s(2131749499, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    e41 G = a18.h().G(R.raw.contact_check, 3, fi6.a0(null, null, 2131749539, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ zu0(s9c s9cVar, nm3 nm3Var, long j, int i) {
        this.d = s9cVar;
        this.e = nm3Var;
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
