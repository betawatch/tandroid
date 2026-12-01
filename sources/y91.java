// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class y91 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        yd2 yd2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            yd2 yd2Var2 = sharedInstance.groupCall;
            TLRPC.GroupCallParticipant groupCallParticipant = yd2Var2 != null ? (TLRPC.GroupCallParticipant) yd2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (groupCallParticipant == null || groupCallParticipant.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new x91(new wi8(1, R.drawable.msg_voice_muted, ve6.M0(z2 ? 2131743038 : 2131742934, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new x91(new wi8(1, R.drawable.msg_voice_muted, ve6.M0(2131742874, null), true), 100, 0));
        } else {
            arrayList2.add(new x91(new wi8(1, R.drawable.msg_voice_unmuted, ve6.M0(2131742937, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new x91(new wi8(2, R.drawable.pip_camera_on, ve6.M0(2131742881, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new x91(new wi8(2, R.drawable.pip_camera_off, ve6.M0(2131742882, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((yd2Var = sharedInstance.groupCall) != null && yd2Var.c()))), 60, 1));
        }
        arrayList2.add(new x91(new wi8(3, R.drawable.msg_endcall, ve6.M0(z ? 2131743008 : 2131743056, null), true), 80, 2));
        Collections.sort(arrayList2, new sa((byte) 15));
        while (arrayList2.size() > i) {
            of4.w(1, arrayList2);
        }
        Collections.sort(arrayList2, new sa((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((x91) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        yd2 yd2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (r11.a) {
                StringBuilder l = mm9.l(i, "call pip: action ", ", camera ");
                l.append(sharedInstance.getVideoState(false));
                l.append(", mic muted ");
                l.append(sharedInstance.isMicMute());
                ae4.b(l.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(bgc.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        jc5.g1(a.b, null, false, true);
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
                if (!z || ((yd2Var = sharedInstance.groupCall) != null && yd2Var.c())) {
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
