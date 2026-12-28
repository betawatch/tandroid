// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.projection.MediaProjectionManager;
import android.text.Editable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ yd5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = 2;
        byte b2 = 1;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                r7 r7Var = mg5Var.a3;
                a8 a8Var = mg5Var.o3;
                a8 a8Var2 = mg5Var.p3;
                a8 a8Var3 = mg5Var.f3;
                ne2 ne2Var = mg5Var.S2;
                if (ne2Var != null && !mg5Var.S3.b) {
                    if (ne2Var.b.join_muted) {
                        int i2 = aje.Qg;
                        a8Var.d(aje.v0(null, i2, false), aje.v0(null, i2, false));
                        a8Var.setChecked(false);
                        int i3 = aje.fh;
                        a8Var2.d(aje.v0(null, i3, false), aje.v0(null, i3, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i4 = aje.fh;
                        a8Var.d(aje.v0(null, i4, false), aje.v0(null, i4, false));
                        a8Var.setChecked(true);
                        int i5 = aje.Qg;
                        a8Var2.d(aje.v0(null, i5, false), aje.v0(null, i5, false));
                        a8Var2.setChecked(false);
                    }
                    mg5Var.d2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(R.drawable.msg_voice_bluetooth);
                            a8Var3.setSubtext(VoIPService.getSharedInstance().currentBluetoothDeviceName != null ? VoIPService.getSharedInstance().currentBluetoothDeviceName : ki6.M0(2131742948, null));
                        } else {
                            int i6 = R.drawable.msg_voice_phone;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i6 = R.drawable.msg_voice_headphones;
                                }
                                a8Var3.setIcon(i6);
                                a8Var3.setSubtext(ki6.M0(VoIPService.getSharedInstance().isHeadsetPlugged() ? 2131742946 : 2131742945, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(R.drawable.msg_voice_speaker);
                                    a8Var3.setSubtext(ki6.M0(2131742944, null));
                                } else {
                                    a8Var3.setIcon(R.drawable.msg_voice_phone);
                                    a8Var3.setSubtext(ki6.M0(2131742945, null));
                                }
                            }
                        }
                    }
                    mg5Var.A1();
                    r7Var.U(null, null);
                    break;
                }
                break;
            case 1:
                rh5.j0 = false;
                mg5Var.dismiss();
                break;
            case 2:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        break;
                    } else {
                        LaunchActivity launchActivity = mg5Var.a2;
                        if (launchActivity != null) {
                            mg5Var.a2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                            break;
                        }
                    }
                }
                break;
            case 3:
                mg5Var.a3.p();
                mg5Var.a2.u0(new xwa());
                mg5Var.dismiss();
                break;
            case 4:
                ne2 ne2Var2 = mg5Var.S2;
                if (ne2Var2 != null && ne2Var2.w) {
                    mg5Var.x1(mg5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 5:
                cf5 cf5Var = mg5Var.z1;
                if (cf5Var.o()) {
                    cf5Var.k();
                    break;
                } else {
                    cf5Var.l();
                    break;
                }
            case 6:
                Editable text = mg5Var.z1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = sy6.e0(mg5Var.a).Z(new CharSequence[]{text}, true, true);
                mg5Var.p1(tL_textWithEntities);
                break;
            case 7:
                int B0 = mg5Var.B0();
                if (B0 > 0 && B0 != Integer.MAX_VALUE) {
                    mg5Var.I1.C0(0, B0, null);
                }
                cf5 cf5Var2 = mg5Var.z1;
                tx3 tx3Var = cf5Var2.a;
                tx3Var.requestFocus();
                yx3 yx3Var = cf5Var2.T;
                if (yx3Var != null) {
                    ((v22) ((pp6) yx3Var).b).v(tx3Var);
                    break;
                } else {
                    nm.J3(tx3Var);
                    break;
                }
                break;
            case 8:
                ne2 ne2Var3 = mg5Var.S2;
                if (ne2Var3 != null && !ne2Var3.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(mg5Var.getContext(), false);
                        break;
                    }
                } else {
                    mg5Var.W0(false);
                    break;
                }
                break;
            case 9:
                ne2 ne2Var4 = mg5Var.S2;
                if (ne2Var4 != null && ne2Var4.w) {
                    mg5Var.x1(mg5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 10:
                ne2 ne2Var5 = mg5Var.S2;
                if (ne2Var5 != null && ne2Var5.w) {
                    mg5Var.x1(mg5Var.G1.getTitleTextView());
                    break;
                }
                break;
            case 11:
                ArrayList arrayList = mg5Var.Q3;
                pa9 pa9Var = mg5Var.v4;
                we5 we5Var = mg5Var.S3;
                qu3 qu3Var = we5Var.l0;
                if (we5Var.k0) {
                    nm.r(qu3Var);
                }
                nm.i3(qu3Var, 3000L);
                we5Var.k0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (mg5Var.w4 == 18) {
                        mg5Var.w4 = (byte) 39;
                        pa9Var.L(39);
                        pa9Var.start();
                    } else {
                        pa9Var.J(0, false, false);
                        mg5Var.w4 = (byte) 18;
                        pa9Var.L(18);
                        pa9Var.start();
                    }
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        lh5 lh5Var = (lh5) arrayList.get(i7);
                        oe2 oe2Var = lh5Var.x;
                        if (oe2Var.a.self && !oe2Var.b) {
                            hh5 hh5Var = lh5Var.a;
                            if (lh5Var.K0 == null) {
                                lh5Var.L0 = false;
                                ImageView imageView = lh5Var.A0;
                                if (imageView == null) {
                                    lh5Var.A0 = new ImageView(lh5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (hh5Var.d.c.S) {
                                    Bitmap bitmap = hh5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        lh5Var.A0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    lh5Var.A0.setAlpha(0.0f);
                                } else {
                                    lh5Var.A0.setAlpha(1.0f);
                                }
                                if (lh5Var.A0.getParent() == null) {
                                    hh5Var.addView(lh5Var.A0);
                                }
                                ((FrameLayout.LayoutParams) lh5Var.A0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                lh5Var.K0 = ofFloat;
                                ofFloat.addUpdateListener(new gh5(lh5Var, (byte) 1));
                                lh5Var.K0.addListener(new jh5(lh5Var, (byte) 2));
                                lh5Var.K0.setDuration(400L);
                                lh5Var.K0.setInterpolator(h63.f);
                                lh5Var.K0.start();
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                if (mg5Var.U0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                mg5Var.m5 = Integer.valueOf(i);
                mg5Var.H1(true, true);
                mg5Var.m5 = null;
                nm.h3(new jx1(mg5Var, i, b2));
                break;
        }
    }
}
