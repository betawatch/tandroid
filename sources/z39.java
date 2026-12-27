// default package

import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class z39 extends FrameLayout implements VoIPService.StateListener {
    public final boolean H;
    public boolean a;
    public final ane b;
    public final w8 c;
    public final LinearLayout d;
    public final ti9 e;
    public final TextView[] f;
    public final ire h;
    public byte n;
    public byte r;
    public boolean s;
    public boolean w;
    public float x;
    public int y;

    public z39(LaunchActivity launchActivity, boolean z) {
        super(launchActivity);
        boolean z2 = true;
        z2 = true;
        this.n = (byte) 1;
        this.r = (byte) 1;
        this.H = z;
        byte b = 3;
        this.f = new TextView[z ? 3 : 2];
        ane aneVar = new ane(launchActivity);
        this.b = aneVar;
        an.B3(aneVar, 2130706432);
        aneVar.setAdapter(new in5(this, b));
        aneVar.setPageMargin(0);
        aneVar.setOffscreenPageLimit(1);
        addView(aneVar, hyg.c(-1.0f, -1));
        aneVar.b(new x39(this));
        ire ireVar = new ire(launchActivity, false, false);
        this.h = ireVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        hre hreVar = ireVar.d;
        hreVar.setScalingType(scalingType);
        ireVar.e0 = (byte) 1;
        ireVar.g0 = true;
        hreVar.setAlpha(0.0f);
        hreVar.setRotateTextureWithScreen(true);
        hreVar.setUseCameraRotation(true);
        addView(ireVar, hyg.c(-1.0f, -1));
        a aVar = new a(launchActivity, null);
        aVar.setBackButtonDrawable(new yf0(false));
        aVar.setBackgroundColor(0);
        hrd.l(aVar, 1, fqd.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new t39(this, true ? (byte) 1 : (byte) 0));
        addView(aVar);
        w8 w8Var = new w8(this, getContext());
        this.c = w8Var;
        w8Var.setMinWidth(an.M(64.0f));
        w8Var.setTag(-1);
        w8Var.setTextSize(1, 14.0f);
        int i = fqd.Wg;
        hrd.X(w8Var, i, null);
        w8Var.setGravity(17);
        w8Var.setTypeface(an.o());
        w8Var.setText(oo6.M0(2131742685, null));
        int M = an.M(6.0f);
        int p = fr2.p(fqd.v0(null, i, false), 76);
        w8Var.setForeground(fqd.h0(M, M, M, M, 0, p, p));
        w8Var.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
        w8Var.setOnClickListener(new py8(this, (byte) 8));
        addView(w8Var, hyg.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.d = linearLayout;
        addView(linearLayout, hyg.e(-2, 64, 80));
        int i2 = 0;
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 >= textViewArr.length) {
                break;
            }
            textViewArr[i2] = new TextView(launchActivity);
            this.f[i2].setTextSize(1, 12.0f);
            this.f[i2].setTextColor(-1);
            this.f[i2].setTypeface(an.o());
            this.f[i2].setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            this.f[i2].setGravity(16);
            this.f[i2].setSingleLine(true);
            this.d.addView(this.f[i2], hyg.o(-2, -1));
            if (i2 == 0) {
                if (this.H) {
                    this.f[i2].setText(oo6.M0(2131742704, null));
                }
                this.f[i2].setText(oo6.M0(2131742850, null));
            } else {
                if (i2 != 1 || !this.H) {
                    this.f[i2].setText(oo6.M0(2131742938, null));
                }
                this.f[i2].setText(oo6.M0(2131742850, null));
            }
            this.f[i2].setOnClickListener(new v0(this, i2, (byte) 19));
            i2++;
        }
        setAlpha(0.0f);
        setTranslationX(an.M(32.0f));
        animate().alpha(1.0f).translationX(0.0f).setDuration(150L).start();
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.h.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.h.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new y39());
            sharedInstance.setLocalSink(this.h.d, false);
        }
        this.b.setCurrentItem(this.H ? 1 : 0);
        ti9 ti9Var = new ti9(launchActivity);
        this.e = ti9Var;
        ti9Var.setPadding(an.M(9.0f), an.M(9.0f), an.M(9.0f), an.M(9.0f));
        ti9Var.setBackground(fqd.I(an.M(48.0f), fr2.p(-16777216, 76)));
        qi9 qi9Var = new qi9(R.raw.voice_mini, an.M(24.0f), an.M(24.0f), true, null);
        ti9Var.setAnimation(qi9Var);
        ti9Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            z2 = false;
        }
        this.w = z2;
        qi9Var.I(z2 ? 69 : 36);
        ti9Var.setOnClickListener(new h46(this, qi9Var, (byte) 29));
        addView(ti9Var, hyg.d(48, 48.0f, 83, 24.0f, 0.0f, 0.0f, 136.0f));
    }

    public final void a(boolean z, boolean z2) {
        if (this.a) {
            return;
        }
        this.a = true;
        c();
        nl5 nl5Var = ((ek5) this).I;
        boolean z3 = nl5Var.s2.w;
        nl5Var.s2 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (z2) {
            if (sharedInstance != null) {
                sharedInstance.setupCaptureDevice(z, z3);
            }
            if (z && sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            nl5Var.H1(true, false);
            nl5Var.S2.B();
            nl5Var.z0(true);
            nl5Var.n1.requestLayout();
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        animate().alpha(0.0f).translationX(an.M(32.0f)).setDuration(150L).setListener(new v48(this, (byte) 29));
        invalidate();
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.n == this.r || sharedInstance == null) {
            return;
        }
        boolean isFrontFaceCamera = sharedInstance.isFrontFaceCamera();
        byte b = this.n;
        if ((b == 1 && !isFrontFaceCamera) || (b == 2 && isFrontFaceCamera)) {
            c();
            this.s = false;
            VoIPService.getSharedInstance().switchCamera();
            this.h.setAlpha(0.0f);
        }
        this.r = this.n;
    }

    public final void c() {
        ire ireVar = this.h;
        if (this.s) {
            try {
                Bitmap bitmap = ireVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), ireVar.d.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(new File(org.telegram.messenger.a.h(), "cthumb" + ((int) this.r) + ".jpg")));
                        View findViewWithTag = this.b.findViewWithTag(Integer.valueOf(this.r - (!this.H ? 1 : 0)));
                        if (findViewWithTag instanceof ImageView) {
                            ((ImageView) findViewWithTag).setImageBitmap(createScaledBitmap);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void d() {
        int i = this.y;
        TextView[] textViewArr = this.f;
        TextView textView = textViewArr[i];
        TextView textView2 = i < textViewArr.length + (-1) ? textViewArr[i + 1] : null;
        getMeasuredWidth();
        float measuredWidth = (textView.getMeasuredWidth() / 2) + textView.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (textView2 != null) {
            measuredWidth2 -= (((textView2.getMeasuredWidth() / 2) + textView2.getLeft()) - measuredWidth) * this.x;
        }
        for (int i2 = 0; i2 < textViewArr.length; i2++) {
            int i3 = this.y;
            float f = 0.9f;
            float f2 = 0.7f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.x;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f2 = 1.0f - f4;
                    f = 1.0f - (f3 * 0.1f);
                } else {
                    f2 = 0.7f + f4;
                    f = 0.9f + (f3 * 0.1f);
                }
            }
            textViewArr[i2].setAlpha(f2);
            textViewArr[i2].setScaleX(f);
            textViewArr[i2].setScaleY(f);
        }
        this.d.setTranslationX(measuredWidth2);
        this.c.invalidate();
        boolean z = this.H;
        ire ireVar = this.h;
        if (z && this.y == 0 && this.x <= 0.0f) {
            ireVar.setVisibility(4);
            return;
        }
        ireVar.setVisibility(0);
        int i4 = this.y + (!z ? 1 : 0);
        byte b = this.n;
        float f5 = this.x;
        if (i4 == b) {
            ireVar.setTranslationX((-f5) * getMeasuredWidth());
        } else {
            ireVar.setTranslationX((1.0f - f5) * getMeasuredWidth());
        }
    }

    public int getBackgroundColor() {
        return fr2.p(fqd.v0(null, fqd.Pg, false), (int) (getAlpha() * 1.0f * 255.0f));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
        if (this.s) {
            return;
        }
        this.s = true;
        this.h.animate().alpha(1.0f).setDuration(250L);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        if (VoIPService.getSharedInstance() != null) {
            this.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        if (z) {
            int M = an.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = an.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        ti9 ti9Var = this.e;
        if (ti9Var != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ti9Var.getLayoutParams();
            if (z) {
                int M3 = an.M(88.0f);
                marginLayoutParams2.leftMargin = M3;
                marginLayoutParams2.rightMargin = M3;
            } else {
                int M4 = an.M(24.0f);
                marginLayoutParams2.leftMargin = M4;
                marginLayoutParams2.rightMargin = M4;
            }
        }
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(an.M(64.0f), TLObject.FLAG_30), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = an.M(64.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).bottomMargin = an.M(136.0f) + i;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
