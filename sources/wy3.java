// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wy3 extends ci0 {
    public final q4b s;
    public TLObject w;

    public wy3(Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.c.setVisibility(8);
        q4b q4bVar = this.e;
        int i = d7c.v6;
        f8c.W(q4bVar, i, z6cVar);
        q4b q4bVar2 = new q4b(context);
        this.s = q4bVar2;
        q4bVar2.setTextSize(16);
        f8c.W(q4bVar2, i, z6cVar);
        q4bVar2.setGravity(uo6.a0 ? 3 : 5);
        addView(q4bVar2);
        boolean z = uo6.a0;
        q4bVar2.setLayoutParams(eff.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // ci0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
