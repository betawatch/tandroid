// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class x0c extends TLObject {
    public boolean archive_and_mute_new_noncontact_peers;
    public lyb disallowed_stargifts;
    public boolean display_gifts_button;
    public int flags;
    public boolean hide_read_marks;
    public boolean keep_archived_folders;
    public boolean keep_archived_unmuted;
    public boolean new_noncontact_peers_require_premium;
    public long noncontact_peers_paid_stars;

    public static x0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (x0c) TLObject.TLdeserialize("GlobalPrivacySettings", i != -908533988 ? i != -29248689 ? null : new y0c() : new z0c(), inputSerializedData, i, z);
    }
}
