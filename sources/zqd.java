// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zqd extends xpd {
    public final /* synthetic */ frd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqd(frd frdVar) {
        super((byte) 4);
        this.r = frdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        nrd nrdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(nrdVar.c.x.get(i), nrdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
