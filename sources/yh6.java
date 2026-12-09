// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.location.Location;
import android.net.Uri;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh6 implements mp5, cp5, vd, op5, wh0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi6 b;

    public /* synthetic */ yh6(qi6 qi6Var, byte b) {
        this.a = b;
        this.b = qi6Var;
    }

    @Override // mp5
    public final boolean a(MotionEvent motionEvent, d65 d65Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        qi6 qi6Var = this.b;
        switch (b) {
            case 0:
                qi6Var.D0();
                if (qi6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-qi6Var.K) / 2.0f);
                    motionEvent2 = motionEvent;
                } else {
                    motionEvent2 = null;
                }
                boolean booleanValue = d65Var.a(motionEvent).booleanValue();
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                return booleanValue;
            default:
                if (qi6Var.J0 == null && qi6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = qi6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        qi6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        qi6Var.s0.playTogether(ObjectAnimator.ofFloat(qi6Var.U, (Property<View, Float>) View.TRANSLATION_Y, qi6Var.B0 - bm.M(10.0f)));
                        qi6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = qi6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        qi6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        qi6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        qi6Var.s0.playTogether(ObjectAnimator.ofFloat(qi6Var.U, (Property<View, Float>) View.TRANSLATION_Y, qi6Var.B0));
                        qi6Var.s0.start();
                        qi6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!qi6Var.K0) {
                            ImageView imageView = qi6Var.a;
                            int i = nwb.jj;
                            lxb.s(imageView, i, qi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            qi6Var.a.setTag(Integer.valueOf(i));
                            qi6Var.K0 = true;
                        }
                        a65 a65Var = qi6Var.F;
                        if (a65Var != null && (location = qi6Var.A0) != null) {
                            location.setLatitude(((np5) a65Var.d().b).a);
                            qi6Var.A0.setLongitude(((np5) qi6Var.F.d().b).b);
                        }
                        qi6Var.Q.L(qi6Var.A0);
                    }
                }
                return d65Var.a(motionEvent).booleanValue();
        }
    }

    @Override // wh0
    public final void b() {
        qi6 qi6Var = this.b;
        qi6Var.w0 = false;
        qi6Var.O0();
    }

    @Override // op5
    public final void c(int i) {
        View childAt;
        qi6 qi6Var = this.b;
        byte b = qi6Var.N0;
        if (i == 1) {
            qi6Var.q0 = -1L;
            if (qi6Var.r0) {
                qi6Var.r0 = false;
                qi6Var.R0();
            }
            if (qi6Var.N) {
                return;
            }
            if ((b == 0 || b == 1) && qi6Var.R.getChildCount() > 0 && (childAt = qi6Var.R.getChildAt(0)) != null) {
                cv cvVar = qi6Var.R;
                View G = cvVar.G(childAt);
                ig9 U = G == null ? null : cvVar.U(G);
                if (U == null || U.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : bm.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    p05 d = qi6Var.F.d();
                    qi6Var.I = ((edf) a.j()).newCameraUpdateLatLngZoom((np5) d.b, d.a);
                    qi6Var.R.A0(0, top + M, null);
                }
            }
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        qi6 qi6Var = this.b;
        switch (b) {
            case 4:
                if (qi6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        qi6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (qi6Var.getParentActivity() != null) {
                    try {
                        qi6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // cp5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        qi6 qi6Var = this.b;
        qi6Var.E0(location);
        qi6Var.getLocationController().n(location, qi6Var.l0);
        qi6Var.l0 = false;
    }
}
