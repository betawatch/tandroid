// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ys4 extends g99 {
    public boolean r;
    public boolean s;
    public final xs4 w;
    public final xs4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [xs4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [xs4] */
    public ys4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: xs4
            public final /* synthetic */ ys4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ys4 ys4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ys4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.L(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                d99 d99Var = fragmentContextView2.E;
                                if (z) {
                                    d99Var.I(0);
                                } else {
                                    d99Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            svb.F0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = ys4Var.y;
                        if (ys4Var.r && VoIPService.getSharedInstance() != null) {
                            ys4Var.r = false;
                            ys4Var.s = true;
                            fragmentContextView3.P = false;
                            ul.f3(ys4Var.w, 90L);
                            try {
                                fragmentContextView3.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: xs4
            public final /* synthetic */ ys4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ys4 ys4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ys4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.L(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                d99 d99Var = fragmentContextView2.E;
                                if (z) {
                                    d99Var.I(0);
                                } else {
                                    d99Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            svb.F0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = ys4Var.y;
                        if (ys4Var.r && VoIPService.getSharedInstance() != null) {
                            ys4Var.r = false;
                            ys4Var.s = true;
                            fragmentContextView3.P = false;
                            ul.f3(ys4Var.w, 90L);
                            try {
                                fragmentContextView3.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        };
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        accessibilityNodeInfo.setText(fg6.M0(this.y.P ? 2131742824 : 2131742887, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        xs4 xs4Var = this.w;
        xs4 xs4Var2 = this.x;
        if (sharedInstance == null) {
            ul.r(xs4Var2);
            ul.r(xs4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            ul.f3(xs4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ul.r(xs4Var);
            if (this.r) {
                ul.r(xs4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.L(15)) {
                    boolean z = fragmentContextView.P;
                    d99 d99Var = fragmentContextView.E;
                    if (z) {
                        d99Var.I(0);
                    } else {
                        d99Var.I(14);
                    }
                }
                fragmentContextView.y.d();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        fragmentContextView.y.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.s = false;
                svb.F0().c(true);
                fragmentContextView.a.h(true);
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
