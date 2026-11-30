// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hq7 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ zh3(gk3 gk3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = gk3Var;
        this.f = chat;
        this.c = j;
        this.b = z;
        this.h = user;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        hq7 hq7Var = this.e;
        switch (b) {
            case 0:
                gk3 gk3Var = (gk3) hq7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat == null) {
                    gk3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        gk3Var.getMessagesController().u(user.id);
                    }
                } else if (gd2.r0(chat)) {
                    gk3Var.getMessagesController().V(0, j, z);
                } else {
                    gk3Var.getMessagesController().e0(-j, gk3Var.getMessagesController().X1(Long.valueOf(gk3Var.getUserConfig().e())), null, z, z);
                }
                gk3Var.getMessagesController().H(gk3Var.Y2);
                break;
            default:
                qfb qfbVar = (qfb) hq7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    fc6.N = fc6.g(qfbVar.b, qfbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                lfb lfbVar = qfbVar.G;
                if (lfbVar != null) {
                    lfbVar.f(false);
                }
                qfbVar.G = null;
                qfbVar.K = false;
                RectF rectF = qfbVar.I;
                Point point = hl.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                qfbVar.H = hl.M(8.0f);
                qfbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(qfbVar.b, storyItem, null);
                lq7.f(qfbVar.c).k(lq7.F2, Long.valueOf(inputGroupCall.id));
                break;
        }
    }

    public /* synthetic */ zh3(qfb qfbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = qfbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
