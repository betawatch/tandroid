// default package

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yn3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r28 e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ TLObject h;

    public /* synthetic */ yn3(eq3 eq3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = eq3Var;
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
        r28 r28Var = this.e;
        switch (b) {
            case 0:
                eq3 eq3Var = (eq3) r28Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat == null) {
                    eq3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        eq3Var.getMessagesController().u(user.id);
                    }
                } else if (fh2.r0(chat)) {
                    eq3Var.getMessagesController().V(0, j, z);
                } else {
                    eq3Var.getMessagesController().f0(-j, eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.getUserConfig().e())), null, z, z);
                }
                eq3Var.getMessagesController().H(eq3Var.b3);
                break;
            default:
                uub uubVar = (uub) r28Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    cn6.Q = cn6.g(uubVar.b, uubVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                pub pubVar = uubVar.J;
                if (pubVar != null) {
                    pubVar.f(false);
                }
                uubVar.J = null;
                uubVar.N = false;
                RectF rectF = uubVar.L;
                Point point = cn.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                uubVar.K = cn.M(8.0f);
                uubVar.p(true);
                e T = LaunchActivity.T();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                T.getOrCreateStoryViewer().J(uubVar.b, storyItem, null);
                v28.f(uubVar.c).k(v28.H2, Long.valueOf(inputGroupCall.id));
                break;
        }
    }

    public /* synthetic */ yn3(uub uubVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = uubVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
