// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class zkc extends TLObject {
    public hjc android_sound;
    public int flags;
    public hjc ios_sound;
    public int mute_until;
    public hjc other_sound;
    public boolean show_previews;
    public boolean silent;
    public hjc stories_android_sound;
    public boolean stories_hide_sender;
    public hjc stories_ios_sound;
    public boolean stories_muted;
    public hjc stories_other_sound;

    public static zkc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_peerNotifySettings_layer47;
        switch (i) {
            case TLRPC.TL_peerNotifySettings_layer47.constructor /* -1923214866 */:
                tL_peerNotifySettings_layer47 = new TLRPC.TL_peerNotifySettings_layer47();
                break;
            case alc.constructor /* -1721619444 */:
                tL_peerNotifySettings_layer47 = new alc();
                break;
            case TLRPC.TL_peerNotifySettings_layer77.constructor /* -1697798976 */:
                tL_peerNotifySettings_layer47 = new TLRPC.TL_peerNotifySettings_layer77();
                break;
            case -1472527322:
                tL_peerNotifySettings_layer47 = new blc();
                break;
            case TLRPC.TL_peerNotifySettings_layer139.constructor /* -1353671392 */:
                tL_peerNotifySettings_layer47 = new TLRPC.TL_peerNotifySettings_layer139();
                break;
            case TLRPC.TL_peerNotifySettingsEmpty_layer77.constructor /* 1889961234 */:
                tL_peerNotifySettings_layer47 = new TLRPC.TL_peerNotifySettingsEmpty_layer77();
                break;
            default:
                tL_peerNotifySettings_layer47 = null;
                break;
        }
        return (zkc) TLObject.TLdeserialize("PeerNotifySettings", tL_peerNotifySettings_layer47, inputSerializedData, i, z);
    }
}
