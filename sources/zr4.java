// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zr4 extends d79 {
    public boolean r;
    public boolean s;
    public final yr4 w;
    public final yr4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [yr4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [yr4] */
    public zr4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: yr4
            public final /* synthetic */ zr4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                zr4 zr4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = zr4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                a79 a79Var = fragmentContextView2.H;
                                if (z) {
                                    a79Var.I(0);
                                } else {
                                    a79Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            ave.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = zr4Var.y;
                        if (zr4Var.r && VoIPService.getSharedInstance() != null) {
                            zr4Var.r = false;
                            zr4Var.s = true;
                            fragmentContextView3.S = false;
                            pm.i3(zr4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: yr4
            public final /* synthetic */ zr4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                zr4 zr4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = zr4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                a79 a79Var = fragmentContextView2.H;
                                if (z) {
                                    a79Var.I(0);
                                } else {
                                    a79Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            ave.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = zr4Var.y;
                        if (zr4Var.r && VoIPService.getSharedInstance() != null) {
                            zr4Var.r = false;
                            zr4Var.s = true;
                            fragmentContextView3.S = false;
                            pm.i3(zr4Var.w, 90L);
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
        accessibilityNodeInfo.setText(rf6.M0(this.y.S ? 2131742638 : 2131742701, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        yr4 yr4Var = this.w;
        yr4 yr4Var2 = this.x;
        if (sharedInstance == null) {
            pm.r(yr4Var2);
            pm.r(yr4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            pm.i3(yr4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(yr4Var);
            if (this.r) {
                pm.r(yr4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    a79 a79Var = fragmentContextView.H;
                    if (z) {
                        a79Var.I(0);
                    } else {
                        a79Var.I(14);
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
                ave.E0().c(true);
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
