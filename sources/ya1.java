// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class ya1 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        ze2 ze2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            ze2 ze2Var2 = sharedInstance.groupCall;
            TLRPC.GroupCallParticipant groupCallParticipant = ze2Var2 != null ? (TLRPC.GroupCallParticipant) ze2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (groupCallParticipant == null || groupCallParticipant.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new xa1(new cn8(1, R.drawable.msg_voice_muted, hi6.M0(z2 ? 2131742948 : 2131742844, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new xa1(new cn8(1, R.drawable.msg_voice_muted, hi6.M0(2131742784, null), true), 100, 0));
        } else {
            arrayList2.add(new xa1(new cn8(1, R.drawable.msg_voice_unmuted, hi6.M0(2131742847, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new xa1(new cn8(2, R.drawable.pip_camera_on, hi6.M0(2131742791, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new xa1(new cn8(2, R.drawable.pip_camera_off, hi6.M0(2131742792, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((ze2Var = sharedInstance.groupCall) != null && ze2Var.c()))), 60, 1));
        }
        arrayList2.add(new xa1(new cn8(3, R.drawable.msg_endcall, hi6.M0(z ? 2131742918 : 2131742966, null), true), 80, 2));
        Collections.sort(arrayList2, new wa((byte) 15));
        while (arrayList2.size() > i) {
            io4.v(1, arrayList2);
        }
        Collections.sort(arrayList2, new wa((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((xa1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        ze2 ze2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (o21.a) {
                StringBuilder l = ps9.l(i, "call pip: action ", ", camera ");
                l.append(sharedInstance.getVideoState(false));
                l.append(", mic muted ");
                l.append(sharedInstance.isMicMute());
                bg4.b(l.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(dlc.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        uf5.g1(a.b, null, false, true);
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
                if (!z || ((ze2Var = sharedInstance.groupCall) != null && ze2Var.c())) {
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
