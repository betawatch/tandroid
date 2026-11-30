// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.KeyEvent;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xmc extends jpc {
    private final Path s;
    public final RectF w;
    public uo x;
    public final /* synthetic */ enc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xmc(Activity activity, boolean z, enc encVar) {
        super(activity);
        this.y = encVar;
        this.c = new on(null);
        this.a = activity;
        setSystemUiVisibility(1792);
        gl.f2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        enc encVar = this.y;
        if (!encVar.E0 || getAlpha() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        float scaleX = encVar.d0.getScaleX() * encVar.d0.getWidth();
        float scaleY = encVar.d0.getScaleY() * encVar.d0.getHeight();
        float x = encVar.d0.getX() + ((encVar.d0.getWidth() - scaleX) / 2.0f);
        float y = encVar.d0.getY() + ((encVar.d0.getHeight() - scaleY) / 2.0f);
        canvas.save();
        this.s.rewind();
        RectF rectF = this.w;
        rectF.set(x, y, scaleX + x, scaleY + y);
        float M = gl.M(4.0f);
        this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.s.close();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        enc encVar = this.y;
        if (encVar.G0 || encVar.E0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4 && keyEvent.getAction() == 1) {
            encVar.g();
            return true;
        }
        if ((keyCode != 25 && keyCode != 24) || encVar.p0 != 15 || (sharedState = VoIPService.getSharedState()) == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        sharedState.stopRinging();
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.y.l1) {
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT < 33 || this.x != null) {
            return;
        }
        this.x = t4.j(this, new pmc(this.y, (byte) 14));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        uo uoVar;
        if (Build.VERSION.SDK_INT >= 33 && (uoVar = this.x) != null) {
            t4.l(this, uoVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
