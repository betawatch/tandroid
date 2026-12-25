// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class yrb extends FrameLayout implements kt4 {
    public final xrb a;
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
    public cxc x;
    public cxc y;

    public yrb(Activity activity) {
        super(activity);
        xrb xrbVar = new xrb(this, activity);
        this.a = xrbVar;
        final byte b = 0;
        xrbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        final byte b2 = 1;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(-1);
        textView.setText(uo6.M0(2131744081, null));
        frameLayout.addView(textView, eff.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xrbVar.addView(frameLayout, eff.s(-2, -1, v28.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: wrb
            public final /* synthetic */ yrb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yrb yrbVar = this.b;
                switch (b3) {
                    case 0:
                        yrbVar.b(-1);
                        break;
                    case 1:
                        yrbVar.b(0);
                        break;
                    default:
                        yrbVar.b(1);
                        break;
                }
            }
        });
        slf.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setTextColor(-1);
        textView2.setText(uo6.M0(2131744035, null));
        frameLayout2.addView(textView2, eff.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xrbVar.addView(frameLayout2, eff.s(-2, -1, v28.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: wrb
            public final /* synthetic */ yrb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yrb yrbVar = this.b;
                switch (b3) {
                    case 0:
                        yrbVar.b(-1);
                        break;
                    case 1:
                        yrbVar.b(0);
                        break;
                    default:
                        yrbVar.b(1);
                        break;
                }
            }
        });
        slf.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setTextColor(-1);
        textView3.setText(uo6.M0(2131743900, null));
        frameLayout3.addView(textView3, eff.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xrbVar.addView(frameLayout3, eff.t(-2, -1, v28.w1, 0, 0, 0, 0));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: wrb
            public final /* synthetic */ yrb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                yrb yrbVar = this.b;
                switch (b32) {
                    case 0:
                        yrbVar.b(-1);
                        break;
                    case 1:
                        yrbVar.b(0);
                        break;
                    default:
                        yrbVar.b(1);
                        break;
                }
            }
        });
        slf.a(frameLayout3);
        addView(xrbVar, eff.e(-2, -1, v28.x1));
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
        ofFloat.addUpdateListener(new grb(this, (byte) 1));
        this.w.setDuration(320L);
        this.w.setInterpolator(k93.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            cxc cxcVar = this.x;
            if (cxcVar != null) {
                cxcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((rtb) this).H.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, kt4
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // kt4
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(mr2.f(f, -1, -16777216));
        this.e.setTextColor(mr2.f(f, -1, -16777216));
        this.h.setTextColor(mr2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(cxc cxcVar) {
        this.x = cxcVar;
    }

    public void setOnSwitchingModeListener(cxc cxcVar) {
        this.y = cxcVar;
    }
}
