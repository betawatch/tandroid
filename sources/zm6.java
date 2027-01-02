// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zm6 extends fzg {
    public int a;
    public final oic b;
    public asc c = new asc();

    public zm6(oic oicVar) {
        this.b = oicVar;
    }

    public static qrc x(asc ascVar) {
        return ascVar.texts.isEmpty() ? new fsc() : ascVar.texts.size() == 1 ? ascVar.texts.get(0) : ascVar;
    }

    @Override // fzg
    public final void a(bm0 bm0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(bm0Var);
        } finally {
            this.a--;
        }
    }

    @Override // fzg
    public final void b(j21 j21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(j21Var);
        } finally {
            this.a--;
        }
    }

    @Override // fzg
    public final void c(jj2 jj2Var) {
        gsc gscVar = new gsc();
        gscVar.text = cn6.l(jj2Var.h);
        w(gscVar);
    }

    @Override // fzg
    public final void d(k43 k43Var) {
        if (k43Var instanceof iab) {
            rsc rscVar = new rsc();
            rscVar.text = y(k43Var);
            w(rscVar);
        } else if (k43Var instanceof mw5) {
            w(cn6.h(((mw5) k43Var).g));
        } else {
            v(k43Var);
        }
    }

    @Override // fzg
    public final void e(e24 e24Var) {
        jsc jscVar = new jsc();
        jscVar.text = y(e24Var);
        w(jscVar);
    }

    @Override // fzg
    public final void i(on5 on5Var) {
        w(y(on5Var));
    }

    @Override // fzg
    public final void k(k86 k86Var) {
        if (!(k86Var instanceof jw5)) {
            v(k86Var);
            return;
        }
        if (!this.c.texts.isEmpty()) {
            w(cn6.l("\n"));
        }
        w(cn6.h(((jw5) k86Var).g));
        w(cn6.l("\n"));
    }

    @Override // fzg
    public final void l(r86 r86Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(r86Var);
        } finally {
            this.a--;
        }
    }

    @Override // fzg
    public final void m(px7 px7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(px7Var);
        } finally {
            this.a--;
        }
    }

    @Override // fzg
    public final void n(n18 n18Var) {
        if (!this.c.texts.isEmpty()) {
            w(cn6.l("\n\n"));
        }
        v(n18Var);
    }

    @Override // fzg
    public final void o(ure ureVar) {
        w(cn6.l(ureVar.g));
    }

    @Override // fzg
    public final void q(jj2 jj2Var) {
        w(cn6.l(jj2Var.h));
    }

    @Override // fzg
    public final void r(e24 e24Var) {
        w(cn6.l("\n"));
    }

    @Override // fzg
    public final void s(on5 on5Var) {
        String str = on5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            esc escVar = new esc();
            escVar.text = y(on5Var);
            escVar.email = trim.substring(7);
            w(escVar);
            return;
        }
        if (trim.startsWith("tel:")) {
            osc oscVar = new osc();
            oscVar.text = y(on5Var);
            oscVar.phone = trim.substring(4);
            w(oscVar);
            return;
        }
        wsc wscVar = new wsc();
        wscVar.text = y(on5Var);
        wscVar.url = trim;
        w(wscVar);
    }

    @Override // fzg
    public final void t(e24 e24Var) {
        w(cn6.l(this.b instanceof vic ? "\n" : " "));
    }

    @Override // fzg
    public final void u(e24 e24Var) {
        wrc wrcVar = new wrc();
        wrcVar.text = y(e24Var);
        w(wrcVar);
    }

    public final void w(qrc qrcVar) {
        this.c.texts.add(qrcVar);
    }

    public final qrc y(wk6 wk6Var) {
        asc ascVar = this.c;
        this.c = new asc();
        v(wk6Var);
        qrc x = x(this.c);
        this.c = ascVar;
        return x;
    }
}
