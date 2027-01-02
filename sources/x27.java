// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x27 extends p74 {
    public final ala X;
    public final /* synthetic */ b37 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x27(b37 b37Var) {
        super(100, false);
        this.Y = b37Var;
        this.X = new ala();
    }

    @Override // p74
    public final ala B1(int i) {
        qnc y;
        u27 u27Var = this.Y.f;
        ala alaVar = this.X;
        int i2 = 0;
        alaVar.c = false;
        if (i == 0) {
            alaVar.a = this.m;
            alaVar.b = r0.e.h;
            alaVar.c = true;
            return alaVar;
        }
        int i3 = i - 1;
        if (u27Var.I() == null && u27Var.Y == null) {
            i = i3;
        }
        alaVar.a = 0.0f;
        alaVar.b = 0.0f;
        Object J = u27Var.J(i);
        if (J instanceof ghb) {
            ghb ghbVar = (ghb) J;
            dsb dsbVar = ghbVar.document;
            if (dsbVar != null) {
                qnc y2 = sc4.y(dsbVar.thumbs, 90, false, null, false);
                alaVar.a = y2 != null ? y2.w : 100.0f;
                alaVar.b = y2 != null ? y2.h : 100.0f;
                while (i2 < ghbVar.document.attributes.size()) {
                    esb esbVar = ghbVar.document.attributes.get(i2);
                    if ((esbVar instanceof lsb) || (esbVar instanceof psb)) {
                        alaVar.a = esbVar.w;
                        alaVar.b = esbVar.h;
                        return alaVar;
                    }
                    i2++;
                }
            } else if (ghbVar.content != null) {
                while (i2 < ghbVar.content.attributes.size()) {
                    esb esbVar2 = ghbVar.content.attributes.get(i2);
                    if ((esbVar2 instanceof lsb) || (esbVar2 instanceof psb)) {
                        alaVar.a = esbVar2.w;
                        alaVar.b = esbVar2.h;
                        return alaVar;
                    }
                    i2++;
                }
            } else if (ghbVar.thumb != null) {
                while (i2 < ghbVar.thumb.attributes.size()) {
                    esb esbVar3 = ghbVar.thumb.attributes.get(i2);
                    if ((esbVar3 instanceof lsb) || (esbVar3 instanceof psb)) {
                        alaVar.a = esbVar3.w;
                        alaVar.b = esbVar3.h;
                        return alaVar;
                    }
                    i2++;
                }
            } else {
                TLRPC.Photo photo = ghbVar.photo;
                if (photo != null && (y = sc4.y(photo.sizes, pm.b1(false), false, null, false)) != null) {
                    alaVar.a = y.w;
                    alaVar.b = y.h;
                }
            }
        }
        return alaVar;
    }

    @Override // k89
    public final int z() {
        u27 u27Var = this.Y.f;
        return (u27Var.I() == null && u27Var.Y == null) ? A() : A() - 1;
    }
}
