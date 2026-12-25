// default package

import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import j$.util.Comparator$-CC;
import j$.util.Comparator$-EL;
import j$.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class z6b {
    public static final zp9 a = x06.u(12);

    public static x06 a(AudioDeviceInfo audioDeviceInfo) {
        List<AudioProfile> audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator$-EL.reversed(Comparator$-CC.comparing(new m20((byte) 0))));
        for (AudioProfile audioProfile : audioProfiles) {
            if (audioProfile.getEncapsulationType() != 1 && swc.P(audioProfile.getFormat())) {
                for (int i : audioProfile.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return x06.q(treeSet);
    }

    public static x06 b(AudioDeviceInfo audioDeviceInfo) {
        int type;
        x06 x06Var;
        int speakerLayoutChannelMask;
        boolean a2 = v5f.a(audioDeviceInfo.getType());
        zp9 zp9Var = a;
        if (!a2) {
            if (audioDeviceInfo.getType() == 1) {
                return x06.u(4);
            }
            int type2 = audioDeviceInfo.getType();
            int i = Build.VERSION.SDK_INT;
            if (type2 == 2) {
                if (i >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return x06.u(Integer.valueOf(speakerLayoutChannelMask));
                }
                b2e.g("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return zp9Var;
            }
            if (i >= 31) {
                if (audioDeviceInfo.getType() == 10) {
                    x06 a3 = a(audioDeviceInfo);
                    if (!a3.isEmpty()) {
                        return a3;
                    }
                    x06 n = m00.n(audioDeviceInfo.getAudioDescriptors());
                    if (!n.isEmpty()) {
                        return n;
                    }
                } else {
                    int type3 = audioDeviceInfo.getType();
                    if (i >= 31 && type3 == 29) {
                        x06 a4 = a(audioDeviceInfo);
                        if (!a4.isEmpty()) {
                            return a4;
                        }
                        List<AudioDescriptor> audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                        if (i >= 34) {
                            if (i < 34 || audioDescriptors == null) {
                                zv4 zv4Var = x06.b;
                                x06Var = zp9.e;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                Iterator<AudioDescriptor> it = audioDescriptors.iterator();
                                while (it.hasNext()) {
                                    AudioDescriptor b = a00.b(it.next());
                                    if (b.getStandard() == 2) {
                                        byte[] descriptor = b.getDescriptor();
                                        if (descriptor.length != 3) {
                                            b2e.g("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                                        } else {
                                            if (Build.VERSION.SDK_INT >= 34 && descriptor.length == 3) {
                                                byte b2 = descriptor[0];
                                                r10 = (b2 & 1) != 0 ? 12 : 0;
                                                if ((b2 & 2) != 0) {
                                                    r10 |= 32;
                                                }
                                                if ((b2 & 4) != 0) {
                                                    r10 |= 16;
                                                }
                                                if ((b2 & 8) != 0) {
                                                    r10 |= v28.V2;
                                                }
                                                if ((b2 & 16) != 0) {
                                                    r10 |= 1024;
                                                }
                                                if ((b2 & 32) != 0) {
                                                    r10 |= 768;
                                                }
                                                if ((b2 & 128) != 0) {
                                                    r10 |= 201326592;
                                                }
                                                byte b3 = descriptor[1];
                                                if ((b3 & 1) != 0) {
                                                    r10 |= 81920;
                                                }
                                                if ((b3 & 2) != 0) {
                                                    r10 |= TLObject.FLAG_13;
                                                }
                                                if ((b3 & 4) != 0) {
                                                    r10 |= 32768;
                                                }
                                                if ((b3 & 8) != 0) {
                                                    r10 |= 6144;
                                                }
                                                if ((b3 & 16) != 0) {
                                                    r10 |= 33554432;
                                                }
                                                if ((b3 & 32) != 0) {
                                                    r10 |= 262144;
                                                }
                                                if ((b3 & 64) != 0) {
                                                    r10 |= 6144;
                                                }
                                                if ((b3 & 128) != 0) {
                                                    r10 |= 3145728;
                                                }
                                                byte b4 = descriptor[2];
                                                if ((b4 & 1) != 0) {
                                                    r10 |= 655360;
                                                }
                                                if ((b4 & 2) != 0) {
                                                    r10 |= TLObject.FLAG_23;
                                                }
                                                if ((b4 & 4) != 0) {
                                                    r10 |= 20971520;
                                                }
                                            }
                                            arrayList.add(Integer.valueOf(r10));
                                        }
                                    }
                                }
                                List.-EL.sort(arrayList, new wa((byte) 3));
                                x06Var = x06.q(arrayList);
                            }
                            if (!x06Var.isEmpty()) {
                                return x06Var;
                            }
                        }
                        x06 n2 = m00.n(audioDescriptors);
                        if (!n2.isEmpty()) {
                            return n2;
                        }
                    }
                }
            }
            if (i >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i >= 31 && type == 22))) {
                x06 a5 = a(audioDeviceInfo);
                if (!a5.isEmpty()) {
                    return a5;
                }
            }
        }
        return zp9Var;
    }
}
