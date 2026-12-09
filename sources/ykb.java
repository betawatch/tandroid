// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ykb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ zkb b;

    public ykb(zkb zkbVar, SurfaceView surfaceView, rkb rkbVar) {
        this.b = zkbVar;
        if (zkbVar.a) {
            with(surfaceView);
        } else {
            with(rkbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        zkb zkbVar = this.b;
        k40 k40Var = zkbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (!this.paused || zkbVar.D0 == null) {
                return;
            }
            prepareStub();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                final byte b = 0;
                bm.f3(new Runnable(this) { // from class: xkb
                    public final /* synthetic */ ykb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        ykb ykbVar = this.b;
                        switch (b2) {
                            case 0:
                                ie8 w = ykbVar.b.w();
                                if (w != null) {
                                    he8 he8Var = w.o1;
                                    if (he8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        k10.q(he8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ie8 w2 = ykbVar.b.w();
                                if (w2 != null) {
                                    he8 he8Var2 = w2.o1;
                                    if (he8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        k10.q(he8Var2.a.id, sb2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
            }
            if (this.a && i == 3) {
                this.a = false;
                final byte b2 = 1;
                bm.f3(new Runnable(this) { // from class: xkb
                    public final /* synthetic */ ykb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        ykb ykbVar = this.b;
                        switch (b22) {
                            case 0:
                                ie8 w = ykbVar.b.w();
                                if (w != null) {
                                    he8 he8Var = w.o1;
                                    if (he8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        k10.q(he8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ie8 w2 = ykbVar.b.w();
                                if (w2 != null) {
                                    he8 he8Var2 = w2.o1;
                                    if (he8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        k10.q(he8Var2.a.id, sb2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
            }
        }
    }
}
