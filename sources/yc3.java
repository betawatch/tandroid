// default package

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.Window;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yc3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public yc3(n4f n4fVar) {
        this.a = (byte) 3;
        this.c = n4fVar;
        Context context = n4fVar.a.getContext();
        CharSequence charSequence = n4fVar.h;
        y8 y8Var = new y8();
        y8Var.e = TLObject.FLAG_12;
        y8Var.g = TLObject.FLAG_12;
        y8Var.l = null;
        y8Var.m = null;
        y8Var.n = false;
        y8Var.o = false;
        y8Var.p = 16;
        y8Var.i = context;
        y8Var.a = charSequence;
        this.b = y8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0247  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        byte b;
        zh5 zh5Var;
        int i;
        final byte b2 = 1;
        final byte b3 = 0;
        switch (this.a) {
            case 0:
                if (!dk3.I4) {
                    dk3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (eve.Q0(string) == null || eve.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (eve.Q0(string2) == null || !eve.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    dve dveVar = eve.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (dveVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = eve.I.o();
                        boolean z = !o;
                        dve Q0 = o ? eve.Q0(str2) : eve.Q0(str);
                        n39 n39Var = ((ad3) this.c).d;
                        n39Var.L(o ? n39Var.e[0] - 1 : 0);
                        ((ad3) this.c).e.getImageView().d();
                        int[] iArr = {(((ad3) this.c).e.getImageView().getMeasuredWidth() / 2) + r12, s98.u(3.0f, ((ad3) this.c).e.getImageView().getMeasuredHeight() / 2, r12)};
                        ((ad3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        int i3 = iArr[1];
                        jq7.e().k(jq7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((ad3) this.c).e.getImageView(), ((ad3) this.c).e, new mu2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = eve.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    n39 n39Var2 = ((ad3) this.c).d;
                    n39Var2.L(o2 ? n39Var2.e[0] - 1 : 0);
                    ((ad3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((ad3) this.c).e.getImageView().getMeasuredWidth() / 2) + i2, s98.u(3.0f, ((ad3) this.c).e.getImageView().getMeasuredHeight() / 2, i3)};
                    ((ad3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i22 = iArr2[0];
                    int i32 = iArr2[1];
                    jq7.e().k(jq7.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((ad3) this.c).e.getImageView(), ((ad3) this.c).e, new mu2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                vb5 vb5Var = (vb5) this.c;
                ti1 ti1Var = vb5Var.v1;
                ivf ivfVar = vb5Var.u1;
                l5 l5Var = vb5Var.m1;
                n39 n39Var3 = vb5Var.D2;
                if (vb5Var.S2 != null && (b = vb5Var.y3) != 3) {
                    if (b == 5) {
                        if (!vb5Var.z3) {
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            vb5Var.z3 = true;
                            cle cleVar = new cle();
                            jc2 jc2Var = vb5Var.S2;
                            cleVar.call = jc2Var.h(jc2Var.a);
                            ConnectionsManager.getInstance(l5Var.a).sendRequest(cleVar, new RequestDelegate(this) { // from class: ea5
                                public final /* synthetic */ yc3 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, bvb bvbVar) {
                                    byte b4 = b3;
                                    yc3 yc3Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (tLObject != null) {
                                                rd7.w1(((vb5) yc3Var.c).m1.a).d4((k8d) tLObject, false);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                rd7.w1(((vb5) yc3Var.c).m1.a).d4((k8d) tLObject, false);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else if (b == 7 || b == 6) {
                        if (b == 6 && (zh5Var = vb5Var.f2) != null) {
                            zh5Var.a();
                        }
                        fle fleVar = new fle();
                        jc2 jc2Var2 = vb5Var.S2;
                        fleVar.call = jc2Var2.h(jc2Var2.a);
                        lwb lwbVar = vb5Var.S2.b;
                        boolean z3 = !lwbVar.schedule_start_subscribed;
                        lwbVar.schedule_start_subscribed = z3;
                        fleVar.subscribed = z3;
                        ConnectionsManager.getInstance(l5Var.a).sendRequest(fleVar, new RequestDelegate(this) { // from class: ea5
                            public final /* synthetic */ yc3 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, bvb bvbVar) {
                                byte b4 = b2;
                                yc3 yc3Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (tLObject != null) {
                                            rd7.w1(((vb5) yc3Var.c).m1.a).d4((k8d) tLObject, false);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            rd7.w1(((vb5) yc3Var.c).m1.a).d4((k8d) tLObject, false);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        vb5Var.D1(vb5Var.S2.b.schedule_start_subscribed ? 7 : 6, true);
                        break;
                    } else if (VoIPService.getSharedInstance() != null && (i = vb5Var.L3) != 1 && i != 2 && i != 6 && i != 5) {
                        byte b4 = vb5Var.y3;
                        if (b4 != 2 && b4 != 4) {
                            try {
                                if (b4 == 0) {
                                    LaunchActivity launchActivity = vb5Var.a2;
                                    if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                        s6i.c(R.raw.permission_request_microphone, 2131742629, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new rn0((byte) 15));
                                        break;
                                    } else {
                                        vb5Var.D1(1, true);
                                        VoIPService.getSharedInstance().setMicMute(false, false, true);
                                        ivfVar.performHapticFeedback(3, 2);
                                    }
                                } else {
                                    vb5Var.D1(0, true);
                                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                                    ivfVar.performHapticFeedback(3, 2);
                                }
                                break;
                            } catch (Exception unused2) {
                                return;
                            }
                        } else if (!vb5Var.c1() && !vb5Var.E2) {
                            vb5Var.E2 = true;
                            pm.E3(ivfVar.getTextView());
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            int nextInt = Utilities.b.nextInt(100);
                            byte b5 = 120;
                            if (nextInt >= 32) {
                                b3 = 240;
                                if (nextInt >= 64) {
                                    b5 = 420;
                                    if (nextInt >= 97) {
                                        b3 = 540;
                                        if (nextInt != 98) {
                                            b5 = 720;
                                        }
                                    }
                                }
                                byte b6 = b3;
                                b3 = b5;
                                b5 = b6;
                            }
                            n39Var3.L(b5);
                            n39Var3.O(b5 - 1, (zq3) this.b);
                            ti1Var.setAnimation(n39Var3);
                            n39Var3.I(b3);
                            ti1Var.d();
                            if (vb5Var.y3 == 2) {
                                long G1 = n57.G1(((pwb) vb5Var.S2.d.f(n57.G1(vb5Var.t2))).peer);
                                VoIPService.getSharedInstance().editCallMember(pth.D(G1) ? rd7.w1(l5Var.a).b2(Long.valueOf(G1)) : rd7.w1(l5Var.a).O0(Long.valueOf(-G1)), null, null, null, Boolean.TRUE, null);
                                vb5Var.D1(4, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                qw6 qw6Var = (qw6) this.c;
                sw6 sw6Var = qw6Var.z.r;
                qx6 qx6Var = (qx6) this.b;
                sw6Var.H = qx6Var;
                qx6Var.l();
                qw6Var.w.setVisibility(4);
                qw6Var.x.setVisibility(0);
                break;
            case 3:
                n4f n4fVar = (n4f) this.c;
                Window.Callback callback = n4fVar.k;
                if (callback != null && n4fVar.l) {
                    callback.onMenuItemSelected(0, (y8) this.b);
                    break;
                }
                break;
            default:
                try {
                    ((Context) this.b).startActivity((Intent) this.c);
                    break;
                } catch (ActivityNotFoundException e) {
                    Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
                    return;
                }
        }
    }

    public /* synthetic */ yc3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public yc3(Context context, Intent intent) {
        this.a = (byte) 4;
        this.b = context;
        this.c = intent;
    }

    public yc3(vb5 vb5Var) {
        this.a = (byte) 1;
        this.c = vb5Var;
        this.b = new zq3(this, (byte) 16);
    }
}
