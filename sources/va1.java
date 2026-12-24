// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class va1 {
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
            arrayList2.add(new ua1(new vo8(1, R.drawable.msg_voice_muted, wi6.M0(z2 ? 2131742867 : 2131742763, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new ua1(new vo8(1, R.drawable.msg_voice_muted, wi6.M0(2131742703, null), true), 100, 0));
        } else {
            arrayList2.add(new ua1(new vo8(1, R.drawable.msg_voice_unmuted, wi6.M0(2131742766, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new ua1(new vo8(2, R.drawable.pip_camera_on, wi6.M0(2131742710, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new ua1(new vo8(2, R.drawable.pip_camera_off, wi6.M0(2131742711, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((ze2Var = sharedInstance.groupCall) != null && ze2Var.c()))), 60, 1));
        }
        arrayList2.add(new ua1(new vo8(3, R.drawable.msg_endcall, wi6.M0(z ? 2131742837 : 2131742885, null), true), 80, 2));
        Collections.sort(arrayList2, new wa((byte) 15));
        while (arrayList2.size() > i) {
            ho4.v(1, arrayList2);
        }
        Collections.sort(arrayList2, new wa((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((ua1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        ze2 ze2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (l21.a) {
                StringBuilder m = nu9.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                zf4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(znc.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        jg5.h1(a.b, null, false, true);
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
