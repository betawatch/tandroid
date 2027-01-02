// default package

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.StatFs;
import java.io.File;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vv1(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        File B;
        boolean z;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                if (b3 == 0) {
                    chatActivityEnterView.s3 = 0;
                }
                chatActivityEnterView.Z0 = null;
                ay1 ay1Var = chatActivityEnterView.Y0;
                if (ay1Var != null) {
                    if (chatActivityEnterView.d9 == null) {
                        ay1Var.setTranslationY(0.0f);
                    }
                    chatActivityEnterView.Y0.setVisibility(8);
                    chatActivityEnterView.f2.removeView(chatActivityEnterView.Y0);
                    if (chatActivityEnterView.y4) {
                        chatActivityEnterView.y4 = false;
                        chatActivityEnterView.Y0 = null;
                    }
                }
                iy1 iy1Var = chatActivityEnterView.R3;
                if (iy1Var != null) {
                    iy1Var.B(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                vb5 vb5Var = (vb5) obj;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(b3);
                    vb5Var.m5 = Integer.valueOf(b3);
                }
                d41 d41Var = new d41(vb5Var.H, new d53());
                Resources resources = vb5Var.getContext().getResources();
                if (b3 == 2) {
                    i = R.drawable.msg_voice_bluetooth;
                } else if (b3 == 0) {
                    i = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                d41Var.N(resources.getDrawable(i).mutate(), vb5.T0(b3)).k(vb5Var.b1());
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                if (yhf.h(launchActivity.S).o()) {
                    try {
                        SharedPreferences g1 = rd7.g1();
                        if ((((b3 == 2 || b3 == 1) && Math.abs(launchActivity.D1 - System.currentTimeMillis()) > 240000) || Math.abs(g1.getLong("last_space_check", 0L) - System.currentTimeMillis()) >= 259200000) && (B = sc4.B(4)) != null) {
                            StatFs statFs = new StatFs(B.getAbsolutePath());
                            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                            if (b3 > 0) {
                                launchActivity.D1 = System.currentTimeMillis();
                            } else if (availableBlocksLong < 52428800) {
                            }
                            g1.edit().putLong("last_space_check", System.currentTimeMillis()).commit();
                            pm.h3(new e16(launchActivity, (byte) 11));
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 3:
                qe6 qe6Var = (qe6) obj;
                qe6Var.Y.g1(0, -pm.M(b3));
                qe6Var.V0(false);
                break;
            case 4:
                ut6 ut6Var = (ut6) obj;
                try {
                    SQLiteCursor queryFinalized = ut6Var.getMessagesStorage().b.queryFinalized("SELECT data FROM emoji_statuses WHERE type = " + ((int) b3) + " LIMIT 1", new Object[0]);
                    if (!queryFinalized.next() || queryFinalized.getColumnCount() <= 0 || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        z = false;
                    } else {
                        ied a = ied.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                        if (a instanceof jed) {
                            jed jedVar = (jed) a;
                            ut6Var.H0[b3] = jedVar.hash;
                            ut6Var.I0[b3] = jedVar.statuses;
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            byteBufferValue.reuse();
                        } catch (Exception e) {
                            e = e;
                            xc4.g(e, true);
                            ut6Var.K0[b3] = true;
                            ut6Var.L0[b3] = false;
                            if (!z) {
                            }
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
                ut6Var.K0[b3] = true;
                ut6Var.L0[b3] = false;
                if (!z) {
                    pm.h3(new kt6(ut6Var, b2));
                    break;
                } else {
                    ut6Var.O(b3, false);
                    break;
                }
                break;
            case 5:
                ((xjf) obj).a(Integer.valueOf(b3));
                break;
            default:
                ena enaVar = (ena) obj;
                za zaVar = enaVar.a;
                if (zaVar != null) {
                    zaVar.k1(new m93(enaVar, b3));
                    break;
                }
                break;
        }
    }
}
