// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zze implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0f b;

    public /* synthetic */ zze(f0f f0fVar, byte b) {
        this.a = b;
        this.b = f0fVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        f0f f0fVar = this.b;
        switch (b) {
            case 0:
                f0fVar.p0((qhe) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    q51 I = x51.b0(f0fVar).I(R.raw.contact_check, qo6.M0(2131742632, null), qo6.M0(2131742630, null));
                    I.j = 5000;
                    I.j();
                    f0fVar.a.j3.O(true);
                    break;
                } else {
                    x51.b0(f0fVar).f0(str, false);
                    break;
                }
            default:
                f0fVar.m0((Boolean) obj);
                break;
        }
    }
}
