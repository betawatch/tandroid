// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class yib extends FrameLayout implements no4 {
    public final xib a;
    public final FrameLayout b;
    public final TextView c;
    public final FrameLayout d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public float n;
    public float r;
    public int s;
    public ValueAnimator w;
    public xmc x;
    public xmc y;

    public yib(Activity activity) {
        super(activity);
        xib xibVar = new xib(this, activity);
        this.a = xibVar;
        final byte b = 0;
        xibVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        final byte b2 = 1;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(-1);
        textView.setText(hi6.M0(2131744188, null));
        frameLayout.addView(textView, h3f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xibVar.addView(frameLayout, h3f.s(-2, -1, rv7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: wib
            public final /* synthetic */ yib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yib yibVar = this.b;
                switch (b3) {
                    case 0:
                        yibVar.b(-1);
                        break;
                    case 1:
                        yibVar.b(0);
                        break;
                    default:
                        yibVar.b(1);
                        break;
                }
            }
        });
        r9f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(-1);
        textView2.setText(hi6.M0(2131744142, null));
        frameLayout2.addView(textView2, h3f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xibVar.addView(frameLayout2, h3f.s(-2, -1, rv7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: wib
            public final /* synthetic */ yib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yib yibVar = this.b;
                switch (b3) {
                    case 0:
                        yibVar.b(-1);
                        break;
                    case 1:
                        yibVar.b(0);
                        break;
                    default:
                        yibVar.b(1);
                        break;
                }
            }
        });
        r9f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(-1);
        textView3.setText(hi6.M0(2131744007, null));
        frameLayout3.addView(textView3, h3f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xibVar.addView(frameLayout3, h3f.t(-2, -1, rv7.w1, 0, 0, 0, 0));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: wib
            public final /* synthetic */ yib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                yib yibVar = this.b;
                switch (b32) {
                    case 0:
                        yibVar.b(-1);
                        break;
                    case 1:
                        yibVar.b(0);
                        break;
                    default:
                        yibVar.b(1);
                        break;
                }
            }
        });
        r9f.a(frameLayout3);
        addView(xibVar, h3f.e(-2, -1, rv7.x1));
    }

    public final void a(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, i);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new daa(this, (byte) 28));
        this.w.setDuration(320L);
        this.w.setInterpolator(f73.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            xmc xmcVar = this.x;
            if (xmcVar != null) {
                xmcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((rkb) this).E.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, no4
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // no4
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(hp2.f(f, -1, -16777216));
        this.e.setTextColor(hp2.f(f, -1, -16777216));
        this.h.setTextColor(hp2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(xmc xmcVar) {
        this.x = xmcVar;
    }

    public void setOnSwitchingModeListener(xmc xmcVar) {
        this.y = xmcVar;
    }
}
