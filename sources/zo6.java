// default package

import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zo6 extends axd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public zo6(TL_iv.PageBlock pageBlock) {
        this.b = pageBlock;
    }

    public static TL_iv.RichText x(TL_iv.textConcat textconcat) {
        return textconcat.texts.isEmpty() ? new TL_iv.textEmpty() : textconcat.texts.size() == 1 ? textconcat.texts.get(0) : textconcat;
    }

    @Override // axd
    public final void a(hl0 hl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(hl0Var);
        } finally {
            this.a--;
        }
    }

    @Override // axd
    public final void b(f21 f21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(f21Var);
        } finally {
            this.a--;
        }
    }

    @Override // axd
    public final void c(ol2 ol2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = cp6.l(ol2Var.h);
        w(textfixed);
    }

    @Override // axd
    public final void d(g73 g73Var) {
        if (g73Var instanceof sib) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(g73Var);
            w(textstrike);
        } else if (g73Var instanceof uy5) {
            w(cp6.h(((uy5) g73Var).g));
        } else {
            v(g73Var);
        }
    }

    @Override // axd
    public final void e(t44 t44Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(t44Var);
        w(textitalic);
    }

    @Override // axd
    public final void i(zp5 zp5Var) {
        w(y(zp5Var));
    }

    @Override // axd
    public final void k(bb6 bb6Var) {
        if (!(bb6Var instanceof ry5)) {
            v(bb6Var);
            return;
        }
        if (!this.c.texts.isEmpty()) {
            w(cp6.l("\n"));
        }
        w(cp6.h(((ry5) bb6Var).g));
        w(cp6.l("\n"));
    }

    @Override // axd
    public final void l(ib6 ib6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ib6Var);
        } finally {
            this.a--;
        }
    }

    @Override // axd
    public final void m(bz7 bz7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(bz7Var);
        } finally {
            this.a--;
        }
    }

    @Override // axd
    public final void n(z28 z28Var) {
        if (!this.c.texts.isEmpty()) {
            w(cp6.l("\n\n"));
        }
        v(z28Var);
    }

    @Override // axd
    public final void o(oqb oqbVar) {
        w(cp6.l(oqbVar.g));
    }

    @Override // axd
    public final void q(ol2 ol2Var) {
        w(cp6.l(ol2Var.h));
    }

    @Override // axd
    public final void r(t44 t44Var) {
        w(cp6.l("\n"));
    }

    @Override // axd
    public final void s(zp5 zp5Var) {
        String str = zp5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(zp5Var);
            textemail.email = trim.substring(7);
            w(textemail);
            return;
        }
        if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(zp5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
            return;
        }
        TL_iv.RichText texturl = new TL_iv.textUrl();
        texturl.text = y(zp5Var);
        texturl.url = trim;
        w(texturl);
    }

    @Override // axd
    public final void t(t44 t44Var) {
        w(cp6.l(this.b instanceof TL_iv.pageBlockBlockquote ? "\n" : " "));
    }

    @Override // axd
    public final void u(t44 t44Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(t44Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(zm6 zm6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(zm6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}
