// default package

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements glc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(int i, long j, glc glcVar, TLRPC.WallPaper wallPaper) {
        this.d = glcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // glc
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
                f8c f8cVar = (f8c) obj3;
                bm3 bm3Var = (bm3) obj2;
                Boolean bool = (Boolean) obj;
                if (f8cVar != null) {
                    f8cVar.finishFragment();
                    bm3Var.removeSelfFromStack();
                } else {
                    bm3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
                        str = bkc.l(X1);
                        chat = X1;
                    } else {
                        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            chat = M0;
                        } else {
                            str = M0.title;
                            chat = M0;
                        }
                    }
                    m41 b0 = m41.b0(S);
                    SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, bool.booleanValue() ? 2131752962 : 2131752961, str));
                    b0.getClass();
                    b0.V(Arrays.asList(chat), V2, null, null).k(false);
                    break;
                }
                break;
            case 1:
                glc glcVar = (glc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                e4d e4dVar = (e4d) obj;
                if (e4dVar == null) {
                    ws5 b2 = ws5.b(wallPaper.document);
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    imageReceiver.A1 = false;
                    Point point = bm.q;
                    imageReceiver.d0(b2, (Math.min(point.x, point.y) / bm.p) + "_" + (Math.max(point.x, point.y) / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                    imageReceiver.h1 = new fg((Object) glcVar, this.b, this.c, (byte) 3);
                    vs5.z().J(imageReceiver, null);
                    break;
                } else {
                    glcVar.a(e4dVar);
                    break;
                }
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    o08.g(j);
                    o08.d.remove(o08.a(i, j));
                    o08.c();
                    o08.s(2131749516, tL_messageActionStarGiftOnchainOffer.gift);
                    break;
                } else {
                    e41 G = o08.h().G(R.raw.contact_check, 3, kh6.a0(null, null, 2131749556, str2));
                    G.u = true;
                    G.j();
                    break;
                }
        }
    }

    public /* synthetic */ zu0(f8c f8cVar, bm3 bm3Var, long j, int i) {
        this.d = f8cVar;
        this.e = bm3Var;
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
