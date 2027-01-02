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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wma {
    public static final da9 a = xp5.u(12);

    public static xp5 a(AudioDeviceInfo audioDeviceInfo) {
        List<AudioProfile> audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator$-EL.reversed(Comparator$-CC.comparing(new p10((byte) 0))));
        for (AudioProfile audioProfile : audioProfiles) {
            if (audioProfile.getEncapsulationType() != 1 && ojf.P(audioProfile.getFormat())) {
                for (int i : audioProfile.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return xp5.q(treeSet);
    }

    public static xp5 b(AudioDeviceInfo audioDeviceInfo) {
        int type;
        xp5 xp5Var;
        int speakerLayoutChannelMask;
        boolean a2 = gth.a(audioDeviceInfo.getType());
        da9 da9Var = a;
        if (!a2) {
            if (audioDeviceInfo.getType() == 1) {
                return xp5.u(4);
            }
            int type2 = audioDeviceInfo.getType();
            int i = Build.VERSION.SDK_INT;
            if (type2 == 2) {
                if (i >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return xp5.u(Integer.valueOf(speakerLayoutChannelMask));
                }
                dog.g("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return da9Var;
            }
            if (i >= 31) {
                if (audioDeviceInfo.getType() == 10) {
                    xp5 a3 = a(audioDeviceInfo);
                    if (!a3.isEmpty()) {
                        return a3;
                    }
                    xp5 n = qz.n(audioDeviceInfo.getAudioDescriptors());
                    if (!n.isEmpty()) {
                        return n;
                    }
                } else {
                    int type3 = audioDeviceInfo.getType();
                    if (i >= 31 && type3 == 29) {
                        xp5 a4 = a(audioDeviceInfo);
                        if (!a4.isEmpty()) {
                            return a4;
                        }
                        List<AudioDescriptor> audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                        if (i >= 34) {
                            if (i < 34 || audioDescriptors == null) {
                                sn4 sn4Var = xp5.b;
                                xp5Var = da9.e;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                Iterator<AudioDescriptor> it = audioDescriptors.iterator();
                                while (it.hasNext()) {
                                    AudioDescriptor b = ez.b(it.next());
                                    if (b.getStandard() == 2) {
                                        byte[] descriptor = b.getDescriptor();
                                        if (descriptor.length != 3) {
                                            dog.g("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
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
                                                    r10 |= jq7.V2;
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
                                xp5Var = xp5.q(arrayList);
                            }
                            if (!xp5Var.isEmpty()) {
                                return xp5Var;
                            }
                        }
                        xp5 n2 = qz.n(audioDescriptors);
                        if (!n2.isEmpty()) {
                            return n2;
                        }
                    }
                }
            }
            if (i >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i >= 31 && type == 22))) {
                xp5 a5 = a(audioDeviceInfo);
                if (!a5.isEmpty()) {
                    return a5;
                }
            }
        }
        return da9Var;
    }
}
