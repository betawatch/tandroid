// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class va1 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        te2 te2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            te2 te2Var2 = sharedInstance.groupCall;
            TLRPC.GroupCallParticipant groupCallParticipant = te2Var2 != null ? (TLRPC.GroupCallParticipant) te2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (groupCallParticipant == null || groupCallParticipant.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new ua1(new zl8(1, R.drawable.msg_voice_muted, jh6.M0(z2 ? 2131742965 : 2131742861, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new ua1(new zl8(1, R.drawable.msg_voice_muted, jh6.M0(2131742801, null), true), 100, 0));
        } else {
            arrayList2.add(new ua1(new zl8(1, R.drawable.msg_voice_unmuted, jh6.M0(2131742864, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new ua1(new zl8(2, R.drawable.pip_camera_on, jh6.M0(2131742808, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new ua1(new zl8(2, R.drawable.pip_camera_off, jh6.M0(2131742809, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((te2Var = sharedInstance.groupCall) != null && te2Var.c()))), 60, 1));
        }
        arrayList2.add(new ua1(new zl8(3, R.drawable.msg_endcall, jh6.M0(z ? 2131742935 : 2131742983, null), true), 80, 2));
        Collections.sort(arrayList2, new va((byte) 15));
        while (arrayList2.size() > i) {
            ah4.v(1, arrayList2);
        }
        Collections.sort(arrayList2, new va((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((ua1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        te2 te2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (o21.a) {
                StringBuilder m = gp9.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                lf4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(djc.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        xe5.g1(a.b, null, false, true);
                        return;
                    } else {
                        sharedInstance.hangUp();
                        return;
                    }
                }
                return;
            }
            int videoState = sharedInstance.getVideoState(false);
            if (videoState == 2) {
                sharedInstance.setVideoState(false, 0);
                return;
            }
            if (a.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                if (!z || ((te2Var = sharedInstance.groupCall) != null && te2Var.c())) {
                    if (videoState == 0) {
                        sharedInstance.createCaptureDevice(false);
                        sharedInstance.requestVideoCall(false);
                    }
                    sharedInstance.setVideoState(false, 2);
                }
            }
        }
    }

    public static long c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return 0L;
        }
        return (((sharedInstance.getVideoState(false) << 1) + (sharedInstance.isMicMute() ? 1L : 0L)) << 1) + (sharedInstance.mutedByAdmin() ? 1L : 0L);
    }
}
