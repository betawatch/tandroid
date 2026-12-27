// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zg2 extends yn1 implements zw3 {
    public final ImageReceiver B0;
    public final je0 C0;
    public final int D0;
    public mz5 E0;
    public boolean F0;
    public boolean G0;

    public zg2(bqd bqdVar, Context context, boolean z) {
        super(bqdVar, context, z);
        this.B0 = new ImageReceiver(this);
        this.C0 = new je0((bqd) null);
        this.D0 = bx3.q(getCurrentAccount()).k();
    }

    @Override // yn1
    public final void C(Canvas canvas) {
        if (this.F0) {
            this.B0.g(canvas);
        }
    }

    @Override // zw3
    public final void S(String str) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        hh7 messageObject = getMessageObject();
        if (messageObject == null || !this.F0 || this.E0 == null) {
            return;
        }
        int size = messageObject.p0.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                tL_photoStrippedSize = null;
                break;
            }
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) messageObject.p0.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                tL_photoStrippedSize = (TLRPC.TL_photoStrippedSize) photoSize;
                break;
            }
            i++;
        }
        this.B0.Y(this.E0, "g", mz5.f(tL_photoStrippedSize, messageObject.n0), "50_50_b", this.C0, 0L, null, messageObject, 1);
        bx3.q(getCurrentAccount()).v(this);
    }

    @Override // yn1
    public final boolean Y(MotionEvent motionEvent, boolean z) {
        if (z && this.F0) {
            float x = motionEvent.getX() - (this.M / 2.0f);
            float y = motionEvent.getY() - getPaddingTop();
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.B0;
            if (action == 0) {
                if (getDelegate() != null && imageReceiver.G(x, y)) {
                    this.G0 = true;
                    q();
                    return true;
                }
            } else if (this.G0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    k();
                    this.G0 = false;
                    if (getDelegate() != null) {
                        getDelegate().p(this);
                        playSoundEffect(0);
                    }
                } else if (action2 != 2) {
                    if (action2 == 3) {
                        k();
                        this.G0 = false;
                        return true;
                    }
                } else if (!imageReceiver.G(x, y)) {
                    this.G0 = false;
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // yn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // yn1, ai0
    public int getBoundsLeft() {
        int boundsLeft = super.getBoundsLeft();
        if (this.F0) {
            ImageReceiver imageReceiver = this.B0;
            if (imageReceiver.U0) {
                return Math.min((this.M / 2) + ((int) imageReceiver.O0), boundsLeft);
            }
        }
        return boundsLeft;
    }

    @Override // yn1, ai0
    public int getBoundsRight() {
        int boundsRight = super.getBoundsRight();
        if (this.F0) {
            ImageReceiver imageReceiver = this.B0;
            if (imageReceiver.U0) {
                return Math.max((this.M / 2) + ((int) imageReceiver.v()), boundsRight);
            }
        }
        return boundsRight;
    }

    @Override // yn1
    public int getCardExtraHeight() {
        if (!this.F0) {
            return 0;
        }
        return an.M(10.0f) + an.u;
    }

    @Override // yn1, pw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // yn1
    public zg7 getCurrentPosition() {
        return null;
    }

    @Override // yn1
    public wd2 getItemType() {
        return wd2.N;
    }

    @Override // yn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // zw3
    public int getObserverTag() {
        return this.D0;
    }

    @Override // yn1
    public ImageReceiver getPhotoImage() {
        return this.B0;
    }

    @Override // yn1, pw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // yn1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.H();
    }

    @Override // yn1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bx3.q(getCurrentAccount()).v(this);
        this.B0.J();
    }

    @Override // yn1
    public final void r(hh7 hh7Var, boolean z, boolean z2) {
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize;
        ImageReceiver imageReceiver;
        bx3 q = bx3.q(getCurrentAccount());
        q.v(this);
        TLRPC.VideoSize videoSize = null;
        this.E0 = null;
        this.G0 = false;
        this.F0 = z;
        ImageReceiver imageReceiver2 = this.B0;
        imageReceiver2.e();
        imageReceiver2.y0 = true;
        imageReceiver2.k1 = null;
        if (!z) {
            imageReceiver2.M(0);
            imageReceiver2.f0(null);
            return;
        }
        imageReceiver2.p0(an.u / 2);
        imageReceiver2.M(1);
        long E0 = hh7.E0(hh7Var.k);
        je0 je0Var = this.C0;
        je0Var.j(E0, null, null, null);
        if (hh7Var.k.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
            imageReceiver = imageReceiver2;
            imageReceiver.c0(null, null, je0Var, null, hh7Var, 0);
        } else {
            if (hh7Var.I1 == null) {
                int size = hh7Var.p0.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        tL_photoStrippedSize = null;
                        break;
                    }
                    TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) hh7Var.p0.get(i);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        tL_photoStrippedSize = (TLRPC.TL_photoStrippedSize) photoSize;
                        break;
                    }
                    i++;
                }
            } else {
                tL_photoStrippedSize = null;
            }
            TLRPC.PhotoSize y = gk4.y(hh7Var.p0, 640, false, null, false);
            if (y != null) {
                TLRPC.Photo photo = hh7Var.k.action.photo;
                if (!photo.video_sizes.isEmpty()) {
                    boolean z3 = pwa.a;
                    if (gl6.e(2048)) {
                        TLRPC.VideoSize z4 = gk4.z(1000, photo.video_sizes);
                        if (hh7Var.z0 || q.c(4, z4.size)) {
                            videoSize = z4;
                        } else {
                            this.E0 = mz5.j(z4, photo);
                            q.a(gk4.t(null, z4), hh7Var, this);
                        }
                    }
                }
                if (videoSize != null) {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Y(mz5.j(videoSize, photo), "g", mz5.f(tL_photoStrippedSize, hh7Var.n0), "50_50_b", hh7Var.I1, 0L, null, hh7Var, 1);
                } else {
                    imageReceiver = imageReceiver2;
                    imageReceiver.Y(mz5.f(y, hh7Var.n0), "150_150", mz5.f(tL_photoStrippedSize, hh7Var.n0), "50_50_b", hh7Var.I1, 0L, null, hh7Var, 1);
                }
            } else {
                imageReceiver = imageReceiver2;
                imageReceiver.f0(je0Var);
            }
        }
        imageReceiver.u0(!PhotoViewer.Q0(hh7Var), false);
    }

    @Override // yn1
    public final void s(CharSequence charSequence) {
        if (this.F0) {
            float f = an.u;
            this.B0.h0((getLayoutWidth() - r4) / 2.0f, an.M(19.0f) + getTextHeight(), f, f);
        }
    }

    @Override // zw3
    public final void F(boolean z) {
    }

    @Override // zw3
    public final void i(long j, long j2) {
    }

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
