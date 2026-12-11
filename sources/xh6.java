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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh6 implements lp5, bp5, ud, np5, xh0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;

    public /* synthetic */ xh6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override // lp5
    public final boolean a(MotionEvent motionEvent, d65 d65Var) {
        MotionEvent motionEvent2;
        Location location;
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                pi6Var.E0();
                if (pi6Var.K != 0.0f) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.offsetLocation(0.0f, (-pi6Var.K) / 2.0f);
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
                if (pi6Var.J0 == null && pi6Var.H0 == null) {
                    if (motionEvent.getAction() == 0) {
                        AnimatorSet animatorSet = pi6Var.s0;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        pi6Var.s0 = animatorSet2;
                        animatorSet2.setDuration(200L);
                        pi6Var.s0.playTogether(ObjectAnimator.ofFloat(pi6Var.U, (Property<View, Float>) View.TRANSLATION_Y, pi6Var.B0 - am.M(10.0f)));
                        pi6Var.s0.start();
                    } else if (motionEvent.getAction() == 1) {
                        AnimatorSet animatorSet3 = pi6Var.s0;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                        }
                        pi6Var.K = 0.0f;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        pi6Var.s0 = animatorSet4;
                        animatorSet4.setDuration(200L);
                        pi6Var.s0.playTogether(ObjectAnimator.ofFloat(pi6Var.U, (Property<View, Float>) View.TRANSLATION_Y, pi6Var.B0));
                        pi6Var.s0.start();
                        pi6Var.Q.H();
                    }
                    if (motionEvent.getAction() == 2) {
                        if (!pi6Var.K0) {
                            ImageView imageView = pi6Var.a;
                            int i = jwb.jj;
                            hxb.s(imageView, i, pi6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            pi6Var.a.setTag(Integer.valueOf(i));
                            pi6Var.K0 = true;
                        }
                        a65 a65Var = pi6Var.F;
                        if (a65Var != null && (location = pi6Var.A0) != null) {
                            location.setLatitude(((mp5) a65Var.d().b).a);
                            pi6Var.A0.setLongitude(((mp5) pi6Var.F.d().b).b);
                        }
                        pi6Var.Q.L(pi6Var.A0);
                    }
                }
                return d65Var.a(motionEvent).booleanValue();
        }
    }

    @Override // xh0
    public final void b() {
        pi6 pi6Var = this.b;
        pi6Var.w0 = false;
        pi6Var.P0();
    }

    @Override // np5
    public final void c(int i) {
        View childAt;
        pi6 pi6Var = this.b;
        byte b = pi6Var.N0;
        if (i == 1) {
            pi6Var.q0 = -1L;
            if (pi6Var.r0) {
                pi6Var.r0 = false;
                pi6Var.S0();
            }
            if (pi6Var.N) {
                return;
            }
            if ((b == 0 || b == 1) && pi6Var.R.getChildCount() > 0 && (childAt = pi6Var.R.getChildAt(0)) != null) {
                bv bvVar = pi6Var.R;
                View G = bvVar.G(childAt);
                zf9 U = G == null ? null : bvVar.U(G);
                if (U == null || U.b() != 0) {
                    return;
                }
                int M = b == 0 ? 0 : am.M(66.0f);
                int top = childAt.getTop();
                if (top < (-M)) {
                    p05 d = pi6Var.F.d();
                    pi6Var.I = ((wcf) a.j()).newCameraUpdateLatLngZoom((mp5) d.b, d.a);
                    pi6Var.R.A0(0, top + M, null);
                }
            }
        }
    }

    @Override // bp5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        pi6 pi6Var = this.b;
        pi6Var.F0(location);
        pi6Var.getLocationController().n(location, pi6Var.l0);
        pi6Var.l0 = false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 4:
                if (pi6Var.getParentActivity() != null) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        pi6Var.getParentActivity().startActivity(intent);
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (pi6Var.getParentActivity() != null) {
                    try {
                        pi6Var.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }
}
