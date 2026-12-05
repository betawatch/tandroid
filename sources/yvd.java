// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yvd extends wud {
    public final /* synthetic */ ewd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yvd(ewd ewdVar) {
        super((byte) 4);
        this.r = ewdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        mwd mwdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(mwdVar.c.x.get(i), mwdVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.s.d.size();
    }
}
